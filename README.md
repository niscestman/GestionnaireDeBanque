# 🏦 BankManager — Gestionnaire de Comptes Bancaires

---

## 📋 Table des matières

- [Présentation](#présentation)
- [Structure du projet](#structure-du-projet)
- [Hiérarchie des classes](#hiérarchie-des-classes)
- [Installation et exécution](#installation-et-exécution)
- [Exemple d'utilisation](#exemple-dutilisation)

---

## Présentation

Ce projet est réalisé dans le cadre du cours **Héritage — POO Java**. Il simule un gestionnaire de comptes bancaires avec trois types de comptes qui héritent tous d'une classe parent commune `BankAccount`.

---

## Structure du projet

```
BankManager/
├── BankAccount.java        # Classe parent (compte bancaire générique)
├── CheckingAccount.java    # Classe enfant (compte courant)
├── SavingsAccount.java     # Classe enfant (compte d'épargne)
├── COD.java                # Classe enfant (certificat de dépôt)
└── BankManager.java        # Classe principale (main)
```

---

## Hiérarchie des classes

```
BankAccount
│   ├── account (numéro de compte)
│   └── balance (solde)
│
├── CheckingAccount  →  + limit (limite de découvert)
├── SavingsAccount   →  + interestRate (taux d'intérêt)
└── COD              →  + durationMonths (durée en mois)
```

| Classe | Type | Attribut supplémentaire |
|--------|------|------------------------|
| `BankAccount` | Classe parent | — |
| `CheckingAccount` | Compte courant | `limit` |
| `SavingsAccount` | Compte d'épargne | `interestRate` |
| `COD` | Certificat de dépôt | `durationMonths` |

---

## Installation et exécution


### Compiler le projet

```bash
javac *.java
```

### Lancer le programme

```bash
java BankManager
```

---

## Exemple d'utilisation

```
=== BANK MANAGER ===

Compte Courant      | Compte: CC-001  | Solde: 150000.0 FCFA | Limite: 500000.0 FCFA
Compte Épargne      | Compte: CE-002  | Solde: 800000.0 FCFA | Taux: 3.5%
Certificat de Dépôt | Compte: COD-003 | Solde: 2000000.0 FCFA | Durée: 12 mois

--- Modification des attributs ---
Nouveau numéro : CC-001-UPDATED
Nouveau solde  : 200000.0 FCFA

====================
```

---
