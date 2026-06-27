scalaVersion := "3.8.4"

lazy val root = rootProject
  .settings(
    name := "hello-world",
    description := "A sophisticated hello world application in Scala 3",
    version := "1.0.0",
    organization := "com.example",

    scalacOptions ++= Seq(
      "-deprecation",
      "-feature",
      "-unchecked",
      "-Xfatal-warnings"
    ),

    libraryDependencies ++= Seq(
      "org.scalameta" %% "munit" % "1.2.3" % Test
    ),

    Test / fork := true
  )
