# Apache Pekko Sample Projects

This repository contains a number of projects that illustrate various usages of [Apache Pekko](https://pekko.apache.org).
Samples are written in Scala and Java and use sbt or maven for build definitions.

## Reviewing changes

**Check new-file license headers before pushing or merging.** List added files separately against the
target mainline (for example, `git diff --name-only --find-renames --diff-filter=A upstream/main...HEAD`).
For stacked pull requests, also compare against the direct parent branch to identify the files added
by this layer. Check the origin and header of each added file. New source and test files written
independently must use the repository's standard ASF Apache-2.0 header without Akka attribution.
Using an existing API or independently implementing equivalent behavior does not make a file
Akka-derived. If you copy or adapt upstream code, check its license and preserve the required notices.
Passing formatting, tests, or CI does not replace this check.

**Keep a stack of focused commits during development and review.** Each commit should explain one
coherent change. Append focused commits for review feedback so reviewers can see what changed
since the previous round. Do not squash or force-push simply to tidy a branch under review.
If the pull request is squash-merged, squash at merge time. For separately reviewable changes
that depend on each other, use stacked pull requests and identify the order in the descriptions.

## Pull request titles

A type prefix is optional. Both `Explain how to run a sample` and
`doc: explain how to run a sample` are descriptive pull request titles.
Individual commits do not need a type prefix. When squash-merging, maintainers can edit
the final commit subject to describe the change.

## License

Please check the individual sample directories for the LICENSE associated with each sample.