name := "pekko-distributed-workers-scala"

version := "1.0"

scalaVersion := "3.3.9"

ThisBuild / evictionErrorLevel := Level.Info
val pekkoVersion = "2.0.0"
val cassandraPluginVersion = "1.1.0"
val logbackVersion = "1.6.8"

Global / cancelable := false

// run in a forked JVM so that sbt keeps the nodes running until Ctrl-C, instead of
// stopping them as soon as the main method returns
run / fork := true

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-cluster-typed" % pekkoVersion,
  "org.apache.pekko" %% "pekko-persistence-typed" % pekkoVersion,
  "org.apache.pekko" %% "pekko-persistence-query" % pekkoVersion,
  "org.apache.pekko" %% "pekko-serialization-jackson" % pekkoVersion,
  "org.apache.pekko" %% "pekko-persistence-cassandra" % cassandraPluginVersion,
  // this allows us to start cassandra from the sample
  "org.testcontainers" % "testcontainers-cassandra" % "2.0.5",
  "ch.qos.logback" % "logback-classic" % logbackVersion,
  // test dependencies
  "org.apache.pekko" %% "pekko-actor-testkit-typed" % pekkoVersion % Test,
  "org.scalatest" %% "scalatest" % "3.2.19" % Test,
  "commons-io" % "commons-io" % "2.22.0" % Test)

addCommandAlias("applyCodeStyle", "scalafmtAll; scalafmtSbt")
addCommandAlias("checkCodeStyle", "scalafmtCheckAll; scalafmtSbtCheck")
