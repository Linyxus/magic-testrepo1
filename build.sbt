ThisBuild / scalaVersion := "3.10.0-RC1-bin-20260726-a036a3a-NIGHTLY"

// Spec strings are an experimental feature of the nightlies, which are not on Maven Central.
ThisBuild / resolvers += "scala-lang nightlies" at "https://repo.scala-lang.org/artifactory/maven-nightlies/"

lazy val root = project
  .in(file("."))
  .enablePlugins(ScalaJSPlugin)
  .settings(
    name := "testrepo1",
    scalaJSUseMainModuleInitializer := true,
    scalaJSLinkerConfig ~= { _.withModuleKind(ModuleKind.ESModule) },
    libraryDependencies += "org.scalameta" %%% "munit" % "1.1.1" % Test,
    // The playground objects are experimental, since a spec string makes them so; their callers
    // must be in experimental mode too, and the whole project is the experiment.
    scalacOptions += "-experimental",
  )
