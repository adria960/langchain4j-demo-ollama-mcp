
1. Download and install ollama.
2. Start ollama na termiinalu
3. Pokreni na drugom:
    ollama pull llama3.1


Pošto oba endpointa u kontroleru koriste @GetMapping na portu 9292 (iz vašeg application.yaml), aplikaciju možete testirati direktno iz browsera, preko Postman-a ili curl-a.

1. Opšti chat agent - Otvorite u browseru ili pošaljite GET zahtjev na:
    http://localhost:9292/api/ai-support?message=What is the capital of Austria?

----------- CONSOLE LOG
2026-12-14T12:50:22.475+01:00  INFO 29016 --- [langchain4j-demo] [nio-9292-exec-9] d.l.http.client.log.LoggingHttpClient    : HTTP request:
           - method: POST
           - url: http://localhost:11434/api/chat
           - headers: [Content-Type: application/json]
           - body: {
             "model" : "llama3.1",
             "messages" : [ {
               "role" : "user",
               "content" : "What is the capital of Austria?"
             } ],
             "options" : {
               "temperature" : 0.2,
               "stop" : [ ]
             },
             "stream" : false,
             "tools" : [ ]
           }

           2026-12-14T12:50:34.052+01:00  INFO 29016 --- [langchain4j-demo] [nio-9292-exec-9] d.l.http.client.log.LoggingHttpClient    : HTTP response:
           - status code: 200
           - headers: [content-length: 373], [content-type: application/json; charset=utf-8], [date: Mon, 14 Dec 2026 11:50:34 GMT]
           - body: {"model":"llama3.1","created_at":"2026-12-14T11:50:34.0267584Z","message":{"role":"assistant","content":"The capital of Austria is Vienna (German: Wien)."},"done":true,"done_reason":"stop","total_duration":11431646300,"load_duration":9465781000,"prompt_eval_count":17,"prompt_eval_cached_count":0,"prompt_eval_duration":617696000,"eval_count":12,"eval_duration":1335746000}


2. Order Support agent (sa bazom i alatima)
-----------------------------------------------------------
    Otvorite u browseru ili pošaljite GET zahtjev na:

    http://localhost:9292/api/ai-support/order?message=Has a refund been initiated for ORD-1006 or should I wait a bit longer?

    (Zamijenite broj narudžbe sa ID-jem koji imate u vašoj ai_javatechie MySQL bazi).


Preko terminala (curl sa kodiranjem razmaka)
----------------------------------------------------------------------------
Ako koristite terminal, --data-urlencode automatski rješava razmake u poruci:

    curl -G "http://localhost:9292/api/ai-support/order" --data-urlencode "message=Provjeri narudzbu broj 1"

(Napomena: Pošto imate log-requests: true i log-responses: true u application.yaml, u konzoli IntelliJ-a/IDE-a ćete odmah vidjeti JSON koji LangChain4j šalje Ollami i da li model poziva vaše @Tool metode).
Javite kakav je odgovor iz browsera/konzole (da li agent uspješno poziva bazu ili vraća grešku).
===============================================================================================

1. Test for order status=SHIPPED
http://localhost:9292/api/ai-support/order?message=Cancel order ORD-1004
Unfortunately, the order ORD-1004 has already been shipped and is in transit.
We cannot cancel it at this time.


2. Test for order status=DELIVERED  -- Note - code only test for SHIPPED status.
http://localhost:9292/api/ai-support/order?message=Cancel order ORD-1002
I'm happy to help you with cancelling your order.
I've checked on the status of your order ORD-1002, and it has been successfully cancelled.
You had ordered the Sony WH-1000XM6, and the payment has been processed.
Since the order has been cancelled, you won't receive the product.
If you have any other questions or need further assistance, please feel free to ask.

3. Test for order status=PROCESSING
http://localhost:9292/api/ai-support/order?message=Cancel order ORD-1009

4 Test for order status=DELAYED
http://localhost:9292/api/ai-support/order?message=Cancel order ORD-1005


5 Test for order status=CANCELLED
http://localhost:9292/api/ai-support/order?message=Cancel order ORD-c

6 Test for order status=ON_HOD
http://localhost:9292/api/ai-support/order?message=Cancel order ORD-104

-----------------------------------

Pattern 1 - Implicit tool

Pattern 2 - @UserMessage with prompt variable
http://localhost:9292/api/ai-support/order/inquiry?customerName=Rahul&orderId=ORD-1001&question=When%20will%20it%20arrive?

Pattern 3