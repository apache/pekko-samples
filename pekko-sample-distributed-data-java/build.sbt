import com.typesafe.sbt.MultiJvmPlugin.multiJvmSettings

val pekkoVersion = "2.0.0"
val logbackVersion = "1.6.8"

val `pekko-sample-distributed-data-java` = project
  .in(file("."))
  .settings(multiJvmSettings: _*)
  .settings(
    organization := "org.apache.pekko",
    // Agrona (used by pekko-remote Artery) needs access to jdk.internal.misc.Unsafe
    MultiJvm / jvmOptions ++= Seq("--add-opens=java.base/jdk.internal.misc=ALL-UNNAMED"),
    version := "1.0",
    scalaVersion := "3.3.9",
    Compile / scalacOptions ++= Seq("-deprecation", "-feature", "-unchecked"),
    Compile / javacOptions ++= Seq("-parameters", "-Xlint:unchecked", "-Xlint:deprecation", "-Xdiags:verbose"),
    run / javaOptions ++= Seq("-Xms128m", "-Xmx1024m", "--add-opens=java.base/jdk.internal.misc=ALL-UNNAMED"),
    libraryDependencies ++= Seq(
      "org.apache.pekko" %% "pekko-cluster-typed" % pekkoVersion,
      "org.apache.pekko" %% "pekko-serialization-jackson" % pekkoVersion,
      "org.apache.pekko" %% "pekko-multi-node-testkit" % pekkoVersion % Test,
      "org.apache.pekko" %% "pekko-actor-testkit-typed" % pekkoVersion % Test,
      "ch.qos.logback" % "logback-classic" % logbackVersion % Test,
      "org.scalatest" %% "scalatest" % "3.2.19" % Test),
    run / fork := true,
    Global / cancelable := false, // ctrl-c
    // disable parallel tests
    Test / parallelExecution := false,
    // show full stack traces and test case durations
    Test / testOptions += Tests.Argument("-oDF"),
    Test / logBuffered := false,
    licenses := Seq(("CC0", url("http://creativecommons.org/publicdomain/zero/1.0"))))
  .configs(MultiJvm)
  .settings(org.scalafmt.sbt.ScalafmtPlugin.scalafmtConfigSettings(MultiJvm))

ThisBuild / javafmtFormatterCompatibleJavaVersion := 17
ThisBuild / javafmtSortImports := false

addCommandAlias("applyCodeStyle", "MultiJvm / scalafmt; scalafmtAll; scalafmtSbt; javafmtAll")
addCommandAlias("checkCodeStyle", "MultiJvm / scalafmtCheck; scalafmtCheckAll; scalafmtSbtCheck; javafmtCheckAll")
