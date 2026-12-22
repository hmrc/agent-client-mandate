import sbt.*

private object AppDependencies {

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"        % "2.15.0",
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30" % "10.10.0",
    "uk.gov.hmrc"       %% "domain-play-30"            % "11.0.0"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30" % "10.10.0",
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-test-play-30" % "2.15.0",
    "org.apache.pekko"  %% "pekko-testkit"          % "1.0.3",
    "org.scalatestplus" %% "scalacheck-1-17"        % "3.2.18.0"
  ).map(_ % Test)

  val itDependencies: Seq[ModuleID] = Seq()

  def apply(): Seq[ModuleID] = compile ++ test
}
