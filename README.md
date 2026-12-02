<div align="center">

# 🔐 File Vault

### Cofre de arquivos de terminal em Java puro — com falhas de segurança plantadas de propósito

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Zero Dependencies](https://img.shields.io/badge/dependencies-zero-success?style=for-the-badge)](.)
[![Security](https://img.shields.io/badge/security-study-red?style=for-the-badge)](./SECURITY.md)
[![License](https://img.shields.io/badge/license-MIT-blue?style=for-the-badge)](./LICENSE)

**Projeto de portfólio focado em segurança de aplicações e DevSecOps**

[Objetivo](#-objetivo) • [Stack](#-stack) • [Como rodar](#-como-rodar) • [Comandos](#-comandos) • [Segurança](#-segurança) • [Autor](#-autor)

</div>

---

## 🎯 Objetivo

Aprender segurança **atacando o próprio código**.

Este projeto existe em duas versões:

| Branch | Descrição |
|---|---|
| 🟥 **`vulnerable`** | Contém falhas de criptografia plantadas de propósito |
| 🟩 **`main`** | Versão corrigida, com cada falha documentada em [`SECURITY.md`](./SECURITY.md) |

Cada falha passou por quatro etapas:

1. **Plantada** de propósito na versão `vulnerable`
2. **Explorada** na prática (com evidência documentada)
3. **Corrigida** na versão `main`
4. **Verificada** com testes que provam que a falha não volta

> 💡 A ideia é simples: **quem só lê sobre segurança não aprende segurança.** Quem quebra o próprio código aprende.

---

## 🛠️ Stack

- ☕ **Java 17+**
- 📦 **Zero dependências externas** — só `javax.crypto`, `java.nio` e `java.io` do JDK
- 💻 Terminal / linha de comando
- 🔒 Criptografia nativa com **AES**, **PBKDF2** e **SecureRandom**

---

## 🚀 Como rodar

### Pré-requisitos

- **JDK 17+** instalado

Verifique com:

```bash
java -version
javac -version