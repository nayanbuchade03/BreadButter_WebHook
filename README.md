# BreadButter-sync

A Proof of Concept (PoC) backend built for my BreadButter engineering application. 

###  The Problem
Currently, the "link-in-bio" world is very manual. Creators have to click "refresh" or manually add links to keep their portfolios up to date. This turns artists into data-entry clerks.

###  The Solution
I built an **Event-Driven Sync System**. It uses a webhook architecture to catch new posts in real-time, routes them through an **AI Enrichment Pipeline** to generate professional tags, and saves them to the database with built-in protection against duplicates.

---

###  Key Technical Highlights

*   **Idempotency:** If network requests are duplicate, then SyncProcessor uses external platform IDs to ensure that even if a webhook fires three times, the creator's portfolio only shows the item once.
*   **AI Enhancement:** I used *Spring Retry* for the AI enrichment. If OpenAI is down or slow, the system retries with a backoff. If it still fails, it catches the error and falls back to default tags so the user's sync is never interrupted.
*   **Java 21:** Utilizing Records for immutable data transfer and a clean Service-Layer architecture.

---

### Architecture Diagram

<div align="center">
  <img src="assets/class.png" alt="System Architecture Diagram" width="100%">
</div>

## To Run

git clone [https://github.com/nayanbuchade03/BreadButter_WebHook.git](https://github.com/nayanbuchade03/BreadButter_WebHook.git)

cd (Project_folder_name)

./mvnw spring-boot:run

---

## Testing (Using Postman)

*   **Endpoint:** POST http://localhost:8080/api/v1/sync/instagram
*   **Payload:**
    json
    {
        "id": "ig_unique_123",
        "caption": "Just finished this 3D render of a futuristic cafe! #3d #design",
        "media_url": "[https://cdn.instagram.com/p/123.jpg](https://cdn.instagram.com/p/123.jpg)"
    }