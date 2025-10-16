ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.12.15"

lazy val root = (project in file("."))
  .settings(
    name := "Solids"

  )


Compile / run := Defaults.runTask(fullClasspath in Compile, mainClass in (Compile, run), runner in (Compile, run)).evaluated
Compile / runMain := Defaults.runMainTask(fullClasspath in Compile, runner in(Compile, run)).evaluated

libraryDependencies ++= Seq(
  "org.apache.spark" %% "spark-core" % "3.3.0" % "provided" , //% "provided->compile"
  "org.apache.spark" %% "spark-sql" % "3.3.0"  % "provided",
)

