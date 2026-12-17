ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.10.0"

lazy val root = (project in file("."))
  .settings(
    Compile / scalaJSUseMainModuleInitializer := true,
    libraryDependencies ++= Seq(
      "org.scala-js" %% "scalajs-dom" % "2.8.1",
      "com.github.japgolly.scalajs-react"  %% "core" % "2.1.3",
      "com.github.kurgansoft.uiglue" %% "uiglue" % "1875023b97af1b03059c2a4ce04164bc6825a17f"
    ),
    resolvers += "jitpack" at "https://jitpack.io"
  ).enablePlugins(ScalaJSPlugin)