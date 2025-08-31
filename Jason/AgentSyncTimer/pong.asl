// Agent pong

/* Initial goals */
!start(0).

/* Plans */
+!start(X) : X < 10000 <- 
  //  .print("Pong ", X); 
    //.wait(1); 
    .send(ping, tell, start(X+1)).

+!start(X) : X >= 10000 <- 
    .print("Pong done."); 
    //.wait(500); 
    .stopMAS.

/* Plan to handle the message from ping */
+start(Y)[source(ping)] : Y < 10000 <- 
    .print("Pong received from Ping ", Y); 
   // .wait(1); 
    !start(Y).

+start(Y)[source(ping)] : Y >= 10000 <- 
    .print("Pong received Ping done."); 
   // .wait(500); 
    .stopMAS.
