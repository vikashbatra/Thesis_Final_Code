// Agent ping

/* Initial goals */
!start(0).

/* Plans */
+!start(X) : X < 10000 <- 
   // .print("Ping ", X); 
 //   .wait(1); 
    .send(pong, tell, start(X+1)).

+!start(X) : X >= 10000 <- 
    .print("Ping done."); 
   // .wait(); 
    .stopMAS.

/* Plan to handle the message from pong */
+start(Y)[source(pong)] : Y < 10000 <- 
    .print("Ping received from Pong ", Y); 
   // .wait(1); 
    !start(Y).

+start(Y)[source(pong)] : Y >= 10000 <- 
    .print("Ping received Pong done."); 
    //.wait(); 
  .stopMAS.
