organization := "org.apache.pekko"
name := "pekko-sample-fsm-scala"

val pekkoVersion = "2.0.0"
val logbackVersion = "1.6.8"

scalaVersion := "3.3.9"
libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor-typed" % pekkoVersion,
  "ch.qos.logback" % "logback-classic" % logbackVersion)

licenses := Seq(
  ("CC0", url("http://creativecommons.org/publicdomain/zero/1.0")))

addCommandAlias("applyCodeStyle", "scalafmtAll; scalafmtSbt")
addCommandAlias("checkCodeStyle", "scalafmtCheckAll; scalafmtSbtCheck")
