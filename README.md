# sutura-demo-ledger-java

**Intentionally vulnerable demo application. Do not deploy. Contains no real secrets.**

A small Java / Spring Boot ledger service used to demonstrate TCS Sutura, an AI-assisted
vulnerability remediation console. GitHub code scanning (CodeQL) and Dependabot report the
weaknesses below; fixes arrive as pull requests for human review.

Deliberate weaknesses: string-built SQL, unchecked file paths, shell commands from input,
open redirect, XML external entities, unsafe Java deserialization, server-side requests to
caller-supplied URLs, DES and MD5, and outdated dependencies (Log4j, Jackson, H2, SnakeYAML,
XStream and others). There is no exploit code. All data is fictional.
