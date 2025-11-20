# 📋 README - API SOAP de Monitoring de Serveurs

## 📖 Description du Projet

Cette API SOAP permet de gérer et monitorer un ensemble de serveurs via des opérations standardisées. Le projet a été développé avec Spring Boot et utilise une base de données H2 en mémoire.

**Branche de développement :** `SOAP`

---

## ✨ Fonctionnalités Principales

### 🔧 Stack Technique

- **Spring Web Services** - Framework SOAP
- **Spring Data JPA** - Persistence des données
- **Lombok** - Réduction du code boilerplate
- **H2 Database** - Base de données en mémoire
- **WSDL** - Contrat de service

### ⚙️ Services Disponibles

- ✅ Création d'un serveur
- ✅ Listage de tous les serveurs
- ✅ Renommage d'un serveur
- ✅ Consultation du statut
- ✅ Démarrage d'un serveur
- ✅ Arrêt d'un serveur
- ✅ Suppression d'un serveur (uniquement si arrêté)

---

## 📁 Architecture du Projet

```
src/main/java/com/example/monitoring/
│
├── MonitoringApplication.java          # Point d'entrée Spring Boot
│
├── config/
│   └── WebServiceConfig.java           # Configuration du service web SOAP
│
├── controller/
│   └── ServerEndpoint.java             # Endpoint SOAP
│
├── entity/
│   └── ServerEntity.java               # Entité JPA (table servers)
│
├── repository/
│   └── ServerRepository.java           # Interface JPA Repository
│
├── service/
│   ├── ServerService.java              # Interface de service
│   └── impl/
│       └── ServerServiceImpl.java      # Implémentation métier
│
└── soap/                                 # Classes générées par JAXB
    ├── ...
```

---

## 🚀 Installation et Démarrage

### Prérequis

- Java 21+
- Maven 3.6+
- Git

### Étapes d'Installation

```bash
# 1. Cloner le dépôt
git clone https://github.com/zeini-23025/SUPNUM_TD1_23025.git

# 2. Accéder au répertoire
cd SUPNUM_TD1_23025

# 3. Basculer sur la branche SOAP
git checkout SOAP

# 4. Lancer l'application
mvn spring-boot:run
```

---

## 🧪 Comment Tester l'API SOAP

L'API SOAP expose un contrat WSDL qui décrit toutes les opérations disponibles. Vous pouvez utiliser un client SOAP comme **SoapUI** ou **Postman** pour envoyer des requêtes.

### 📍 URLs Clés

- **WSDL (contrat de service)** : `http://localhost:8080/ws/servers.wsdl`
- **Endpoint du service** : `http://localhost:8080/ws`
- **Console H2 (base de données)** : `http://localhost:8080/h2-console`

### 🛠️ Tester avec un Client SOAP (Exemple avec SoapUI)

1.  **Créez un nouveau projet SOAP** dans SoapUI.
2.  **Importez le WSDL** en utilisant l'URL : `http://localhost:8080/ws/servers.wsdl`.
3.  SoapUI générera automatiquement des exemples de requêtes pour toutes les opérations (createServer, listServers, etc.).
4.  Modifiez les requêtes et envoyez-les à l'endpoint `http://localhost:8080/ws`.

### 📄 Exemples de Requêtes SOAP

Voici des exemples de corps de requête que vous pouvez utiliser.

#### Créer un serveur

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:mon="http://example.com/monitoring">
   <soapenv:Header/>
   <soapenv:Body>
      <mon:createServerRequest>
         <mon:name>MonNouveauServeur</mon:name>
         <mon:ipAddress>192.168.1.100</mon:ipAddress>
      </mon:createServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Lister tous les serveurs

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:mon="http://example.com/monitoring">
   <soapenv:Header/>
   <soapenv:Body>
      <mon:listServersRequest/>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Démarrer un serveur (avec l'ID 1)

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:mon="http://example.com/monitoring">
   <soapenv:Header/>
   <soapenv:Body>
      <mon:startServerRequest>
         <mon:id>1</mon:id>
      </mon:startServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

---

## 👨‍💻 Auteur

**Étudiant SUPNUM**
Matricule : `23025`

---