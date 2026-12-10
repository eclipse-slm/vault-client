# vault-client

Java client for the Vault HTTP API as used by Eclipse SLM. SLM runs [OpenBao](https://openbao.org/) (the MPL 2.0
fork of HashiCorp Vault with the same API); the client works with both.
It wraps the Vault HTTP API (KV, PKI, ACL policies and identity groups, auth methods) and
ships a Testcontainers based OpenBao for tests.

| Module | Artifact | Content |
|---|---|---|
| `vault.model` | `org.eclipse.slm:vault.model` | request and response models, exceptions |
| `vault.client` | `org.eclipse.slm:vault.client` | `VaultClient` with `kv()`, `pki()`, `acl()`, `auth()` |
| `vault.testing` | `org.eclipse.slm:vault.testing` | `VaultTestContainer` for integration tests |

Package: `org.eclipse.slm.vault.*`. Versions follow semantic versioning, starting with `1.0.0`.

```xml
<dependency>
    <groupId>org.eclipse.slm</groupId>
    <artifactId>vault.client</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

Snapshots are published to
`https://central.sonatype.com/repository/maven-snapshots/`.

## Build

```
mvn verify -Dgpg.skip=true
```

The tests start an OpenBao container (`openbao/openbao`) with Testcontainers and need a Docker daemon.

## History

The code was extracted with its history from `common/common.vault` of
[eclipse-slm/slm](https://github.com/eclipse-slm/slm).

## License

Apache License 2.0, see [LICENSE](LICENSE).
