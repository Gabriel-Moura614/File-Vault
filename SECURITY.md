# 🔒 Relatório de Segurança — File Vault

Documentação completa das falhas de segurança **plantadas de propósito** na versão `vulnerable` do projeto, como cada uma foi explorada, o impacto real e como foi corrigida na versão `main`.

> ⚠️ **Aviso:** este projeto tem falhas intencionais. Nunca use a versão `vulnerable` para proteger dados reais. Ela existe apenas para fins educacionais.

---

## 📋 Metodologia

Cada falha segue o mesmo formato:

| Etapa | Descrição |
|---|---|
| **O que é** | Descrição técnica da falha |
| **Como explorei** | Passos concretos para reproduzir |
| **Impacto** | O que um atacante consegue com isso |
| **Correção** | O que foi feito na versão `main` |

**Ambiente de teste:**
- JDK 17+
- Terminal (bash no Linux/macOS, CMD/PowerShell no Windows)
- Ferramentas auxiliares: `xxd`, `javap`, editor hexadecimal (HxD, `hexdump`)

---

## 🔴 Versão `vulnerable`

### 1. Chave criptográfica hardcoded

**O que é:** a chave AES é uma constante no `CryptoService.java`. Não é derivada da senha do usuário.

```java
// exemplo do código vulnerável
private static final byte[] KEY = "minhasenha123".getBytes();