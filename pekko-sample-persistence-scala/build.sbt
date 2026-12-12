organization := "org.apache.pekko"
name := "pekko-sample-persistence-scala"

scalaVersion := "3.3.9"

val pekkoVersion = "2.0.0"
val logbackVersion = "1.6.8"

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-persistence-typed" % pekkoVersion,
  "org.apache.pekko" %% "pekko-serialization-jackson" % pekkoVersion,
  "ch.qos.logback" % "logback-classic" % logbackVersion,
  "org.apache.pekko" %% "pekko-actor-testkit-typed" % pekkoVersion % Test,
  "org.scalatest" %% "scalatest" % "3.2.19" % Test)

Compile / scalacOptions ++= Seq("-deprecation", "-feature", "-unchecked")

// show full stack traces and test case durations
Test / testOptions += Tests.Argument("-oDF")
Test / logBuffered := false

licenses := Seq(("CC0", url("http://creativecommons.org/publicdomain/zero/1.0")))

addCommandAlias("applyCodeStyle", "scalafmtAll; scalafmtSbt")
addCommandAlias("checkCodeStyle", "scalafmtCheckAll; scalafmtSbtCheck")
