# CI/CD Jenkins pipeline

A Jenkins pipeline that checks out this repo, compiles it, runs the tests, and publishes the JUnit report. The code under test is a small publish gate: a build may be published only when failed and error counts are both zero.

Portfolio sample. It does not connect to a production Jenkins server. Create a Pipeline job, point it at this repository, and set the script path to `Jenkinsfile`. Maven and Java 17 need to be on the agent `PATH`.

The same checks run on GitHub Actions (`.github/workflows/ci.yml`) so a push shows a result without a local Jenkins controller.

## Stages

1. Checkout
2. Build (`mvn -B -DskipTests compile`)
3. Test (`mvn -B test`)
4. Publish results (JUnit XML from Surefire)

The job has a `SUITE` parameter (`smoke` or `regression`). It is printed in the log. This repo runs the same gate for both values. A larger setup would map `smoke` and `regression` onto the other repositories:

- https://github.com/gunasree1308-bot/selenium-automation-scripts
- https://github.com/gunasree1308-bot/api-automation-restassured
- https://github.com/gunasree1308-bot/backend-sql-validation

## Run locally

```bash
mvn -B test
```
