# 🔍 DÉBOGAGE - Instructions de Test

## 🎯 OBJECTIF

Identifier pourquoi le login échoue après inscription et déconnexion.

---

## 🧪 TEST À EFFECTUER

### Étape 1 : Créer un nouveau compte

```
1. Ouvrez l'app RentCar
2. Cliquez "Sign Up"
3. Remplissez le formulaire :
   - Prénom: Test
   - Nom: Debug
   - Email: test@debug.com
   - Téléphone: +33 6 12 34 56 78
   - Password: debug123
   - Confirmer: debug123
4. Cliquez "Créer mon compte"
5. ✅ Si le compte est créé, passez à l'étape 2
   ❌ Si erreur, notez le message
```

### Étape 2 : Déconnexion

```
1. Profil (coin supérieur droit)
2. "Se déconnecter"
3. Confirmer
4. ✅ Retour à l'écran de login
```

### Étape 3 : Reconnexion (LE TEST)

```
1. Email: test@debug.com
2. Password: debug123
3. Cliquez "Login"
4. ✅ Si ça marche → PROBLÈME RÉSOLU !
   ❌ Si "Invalid credentials" → Vérifier les logs
```

---

## 📋 RÉCUPÉRER LES LOGS

### Pendant le test, les logs affichent :

**Lors de l'inscription :**
```
AuthRepository: === REGISTRATION ATTEMPT ===
AuthRepository: Email: test@debug.com
AuthRepository: Password: debug123
AuthRepository: Name: Test Debug
AuthRepository: Saving user to Room DB...
AuthRepository: UserEntity - email: test@debug.com, password: debug123
AuthRepository: ✅ User registered and saved to Room DB
AuthRepository: Verification - User found in DB: true
AuthRepository: Verification - Saved password: debug123
```

**Lors de la reconnexion :**
```
AuthRepository: === LOGIN ATTEMPT ===
AuthRepository: Email: test@debug.com
AuthRepository: Password length: 8
AuthRepository: Cached user found: true/false
AuthRepository: User found in Room DB: test@debug.com
AuthRepository: Has password: true/false
AuthRepository: Stored password: [password_stocké]
AuthRepository: Input password: debug123
AuthRepository: Passwords match: true/false
```

---

## 🔍 ANALYSE DES LOGS

### Scénario 1 : Utilisateur non trouvé

```
AuthRepository: Cached user found: false
AuthRepository: User not in Room DB, trying MockDataService...
```

**Problème :** L'utilisateur n'est pas sauvegardé dans la DB

**Solution :** Vérifier que `userDao.insertUser()` fonctionne

---

### Scénario 2 : Mot de passe null

```
AuthRepository: Cached user found: true
AuthRepository: Has password: false
AuthRepository: ❌ Invalid password
```

**Problème :** Le password n'a pas été sauvegardé

**Solution :** Vérifier que `.copy(password = password)` fonctionne

---

### Scénario 3 : Mots de passe ne correspondent pas

```
AuthRepository: Stored password: abc123
AuthRepository: Input password: debug123
AuthRepository: Passwords match: false
```

**Problème :** Le password sauvegardé est différent

**Solution :** Vérifier l'encodage/décodage

---

### Scénario 4 : Tout fonctionne

```
AuthRepository: Cached user found: true
AuthRepository: Has password: true
AuthRepository: Stored password: debug123
AuthRepository: Input password: debug123
AuthRepository: Passwords match: true
AuthRepository: ✅ Login successful
```

**Résultat :** PROBLÈME RÉSOLU !

---

## 🛠️ SOLUTIONS POSSIBLES

### Si l'utilisateur n'est pas sauvegardé :

1. Vérifier que la DB n'est pas en lecture seule
2. Vérifier les permissions
3. Désinstaller et réinstaller l'app

### Si le password est null :

1. Vérifier que `UserEntity` a bien le champ `password`
2. Vérifier que `.copy(password = password)` est appelé
3. Vérifier la migration de la DB (version 2)

### Si les passwords ne correspondent pas :

1. Vérifier qu'il n'y a pas de trim() ou de modification
2. Vérifier l'encodage UTF-8
3. Vérifier qu'il n'y a pas de hash

---

## 📱 COMMANDES LOGCAT

Pour voir les logs en temps réel :

```bash
# Filtrer les logs AuthRepository
adb logcat | grep AuthRepository

# Ou avec plus de détails
adb logcat -s AuthRepository:D
```

---

## ✅ CHECKLIST DE VÉRIFICATION

Avant de tester :

- [ ] App compilée et installée
- [ ] Logcat ouvert et filtré sur "AuthRepository"
- [ ] Email de test choisi (ex: test@debug.com)
- [ ] Password de test choisi (ex: debug123)

Pendant le test :

- [ ] Inscription réussie
- [ ] Logs de registration visibles
- [ ] Vérification "User found in DB: true"
- [ ] Vérification "Saved password" correspond
- [ ] Déconnexion effectuée
- [ ] Tentative de reconnexion
- [ ] Logs de login visibles

Résultat :

- [ ] Login réussi ✅
- [ ] OU logs d'erreur capturés ❌

---

## 🎯 RÉSULTAT ATTENDU

### SI TOUT FONCTIONNE :

```
1. Inscription → ✅
2. Logs montrent password sauvegardé → ✅
3. Déconnexion → ✅
4. Login → ✅
5. Logs montrent passwords match → ✅
```

### SI ÇA NE FONCTIONNE PAS :

Les logs nous donneront exactement où est le problème :
- DB non accessible ?
- Password non sauvegardé ?
- Password sauvegardé incorrectement ?
- Erreur de comparaison ?

---

**Avec ces logs détaillés, nous pourrons identifier EXACTEMENT le problème !**

**Date : 18/12/2025**  
**Version : 1.5 (Debug)**

