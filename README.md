Java: add com.multifactor:multifactor from Maven Central.

# Multifactor for Java

People share their online accounts with your app through Multifactor, and your AI agent uses them in short sessions, without ever seeing a password. This is the SDK for Java, `com.multifactor:multifactor`.

```xml
<dependency>
  <groupId>com.multifactor</groupId>
  <artifactId>multifactor</artifactId>
  <version>1.0.2</version>
</dependency>
```

It supports Java 17, 21, 25, and 27: the long-term releases from 17 on, and the newest. It calls the API with the JDK's own `java.net.http`, and its cryptography is `javax.crypto`.

## Your key

The SDK reads your app's API key from `MULTIFACTOR_API_KEY`, or takes it as `new Multifactor(apiKey)`. It sends only the key's first half; the second half stays on your server.

## Ask someone to share an account

```java
var multifactor = new Multifactor();

// On your server: a portal for one person, and the half your page hands the window.
var portal = multifactor.portals.create(new CreatePortal().services(List.of("amazon.com")).access("full"));
System.out.println(portal.id + " " + portal.pageHalf);
```

## Start a session

```java
var session = multifactor.sessions.start(new StartSession().account("acc_Q3mZ8vT1sB6n"));

try (var playwright = Playwright.create()) {
    var browser = playwright.chromium().launch();
    // Sets the session's cookie and opens its address. Closing the browser ends the session.
    session.attach(browser.newPage());
    // ...
    browser.close();
}
```

Any other browser tool uses the session's own values: `session.cookie()` (set it before the first page load), `session.header()` (for a tool that keeps no cookies), or `session.address` and `session.key()` (for a tool that can only open an address and type). A session is one visit, by one browser. If someone else opened it first, the SDK ends it and throws `SessionClaimedException` with their IP address and browser. It lasts an hour unless you ask for longer, and 24 hours at most; `session.end()` ends it sooner. `attach` needs Playwright for Java (`com.microsoft.playwright:playwright`) in your project.

## Every call

Every call of the API is a method, by resource: `services`, `portals`, `accounts`, `sessions`, `webhookEndpoints`, `webhookDeliveries`, `events`, and `usage`. Long lists come a page at a time; iterating a page reads them all:

```java
for (var account : multifactor.accounts.list(null)) {
    System.out.println(account.id + " " + account.status);
}
```

Every call that makes something carries a retry key; pass `RequestOptions.idempotencyKey(...)` to choose it. Every error the API answers is a `MultifactorException` with its `code()`, its sentence, and its `docsUrl()`.

## Check a webhook

```java
var event = Webhooks.verify(body, headers, "whsec_...");
```

It refuses a delivery whose signature does not match, or that is more than five minutes old.

## More

The docs: https://multifactor.com/docs. The API's address is `https://api.multifactor.com/v1`; set `MULTIFACTOR_API_URL` to call another.

MIT licence.
