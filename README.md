# Spring Security Demo - Authentification In-Memory

Projet de démonstration de Spring Security avec authentification in-memory, développé avec Spring Boot 3.5.6.

## 📋 Description

Application Spring Boot démontrant l'implémentation de Spring Security avec:
- Authentification par formulaire (form-based authentication)
- Gestion des utilisateurs en mémoire (in-memory)
- Autorisation basée sur les rôles
- Encodage des mots de passe avec BCrypt

## 🚀 Technologies Utilisées

- **Java**: 17
- **Spring Boot**: 3.5.6
- **Spring Security**: Authentification et autorisation
- **Spring Web**: API REST
- **Spring Boot Actuator**: Monitoring et métriques
- **Maven**: Gestion des dépendances

## 📦 Prérequis

- Java 17 ou supérieur
- Maven 3.6+

## 🔧 Installation

1. Cloner le repository:
```bash
git clone <repository-url>
cd spring-security-inmemory-demo
```

2. Compiler le projet:
```bash
mvn clean install
```

3. Lancer l'application:
```bash
mvn spring-boot:run
```

Ou avec le wrapper Maven:
```bash
./mvnw spring-boot:run
```

L'application démarrera sur `http://localhost:8080`

## 👥 Utilisateurs Configurés

L'application dispose de deux utilisateurs préconfigurés en mémoire:

| Username | Password  | Rôle    |
|----------|-----------|---------|
| admin    | admin123  | ADMIN   |
| user     | user123   | USER    |

## 🔐 Endpoints Disponibles

### Endpoints Publics
- `GET /public` - Page publique accessible sans authentification
  - Retourne: "Page publique accessible sans authentification"

### Endpoints Authentifiés
- `GET /` - Page d'accueil (nécessite authentification)
  - Retourne: "Bienvenue sur l'application sécurisée"
  
- `GET /xyz` - Page xyz (nécessite authentification)
  - Retourne: "Page xyz"

### Endpoints Admin
- `GET /admin` - Page réservée aux administrateurs (nécessite rôle ADMIN)
  - Retourne: "Page ADMIN - accès réservé"

## 🛡️ Configuration de Sécurité

### Règles d'Autorisation

- `/public` - Accessible à tous (pas d'authentification requise)
- `/admin` - Accessible uniquement aux utilisateurs avec le rôle ADMIN
- Toutes les autres routes - Authentification requise

### Authentification

- **Type**: Form-based authentication (formulaire de connexion)
- **Encodage**: BCrypt pour les mots de passe
- **Logout**: Activé par défaut

## 📝 Structure du Projet

```
src/
├── main/
│   ├── java/
│   │   └── com/example/spring_security_demo/
│   │       ├── SpringSecurityDemoApplication.java    # Classe principale
│   │       ├── config/
│   │       │   └── SecurityConfig.java               # Configuration de sécurité
│   │       └── controller/
│   │           └── HomeController.java               # Contrôleurs REST
│   └── resources/
│       ├── application.properties                     # Configuration de l'application
│       ├── static/                                    # Ressources statiques
│       └── templates/                                 # Templates (si nécessaire)
└── test/
    └── java/
        └── com/example/spring_security_demo/
            └── SpingSecurityDemoApplicationTests.java # Tests
```

## 🧪 Tests

Exécuter les tests unitaires:
```bash
mvn test
```

## 📖 Utilisation

### 1. Accéder à la page publique (sans authentification)
```bash
curl http://localhost:8080/public
```

### 2. Accéder à la page d'accueil (avec authentification)
```bash
# Navigateur: http://localhost:8080/
# Vous serez redirigé vers le formulaire de connexion
```

### 3. Accéder à la page admin
```bash
# Navigateur: http://localhost:8080/admin
# Connectez-vous avec: admin / admin123
```

### 4. Page de connexion par défaut
Spring Security génère automatiquement une page de connexion accessible à:
```
http://localhost:8080/login
```

### 5. Déconnexion
```
http://localhost:8080/logout
```

## 🔒 Détails de Sécurité

### SecurityConfig.java

Le fichier de configuration définit:
- **SecurityFilterChain**: Configuration des règles HTTP security
- **UserDetailsService**: Service de gestion des utilisateurs in-memory
- **PasswordEncoder**: BCryptPasswordEncoder pour l'encodage des mots de passe

### Personnalisation

Pour ajouter un nouvel utilisateur, modifiez `SecurityConfig.java`:

```java
UserDetails newUser = User.withUsername("newuser")
    .password(passwordEncoder().encode("password"))
    .roles("USER")
    .build();
```

## 📊 Actuator Endpoints

Spring Boot Actuator est inclus. Les endpoints de monitoring sont disponibles:
- `/actuator/health` - Santé de l'application
- `/actuator/info` - Informations sur l'application

## 🤝 Contribution

Les contributions sont les bienvenues! N'hésitez pas à:
1. Fork le projet
2. Créer une branche pour votre fonctionnalité
3. Commit vos changements
4. Push vers la branche
5. Ouvrir une Pull Request

## 📄 Licence

Ce projet est un projet de démonstration à des fins éducatives.

## 📧 Contact

Pour toute question ou suggestion, n'hésitez pas à ouvrir une issue.

## 🎯 Points Clés à Retenir

- ⚠️ **IMPORTANT**: Cette configuration utilise des utilisateurs en mémoire, ce qui est approprié uniquement pour le développement et les démonstrations
- 🔐 Les mots de passe sont encodés avec BCrypt pour plus de sécurité
- 🎨 Spring Security génère automatiquement un formulaire de connexion
- 🔄 Pour un environnement de production, il est recommandé d'utiliser une base de données pour stocker les utilisateurs
- ✅ L'application utilise les dernières versions de Spring Boot et Spring Security

## 📚 Ressources Supplémentaires

- [Documentation Spring Security](https://docs.spring.io/spring-security/reference/)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Guide Spring Security](https://spring.io/guides/gs/securing-web/)
