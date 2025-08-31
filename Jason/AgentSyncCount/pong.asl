// Agent pong

/* Initial goals */
!start.

/* Plans */
+!start <- 
    .println("Pong agent started");
    !!perform_tasks(0).  // Start with elapsed time 0

+!perform_tasks(ElapsedTime) : 
    ElapsedTime < 1800000 <- // 1 minute = 60000 milliseconds 1800000
    Number = (ElapsedTime / 1000) + 1;
    .send(ping, tell, start(Number+1));
    .print("Pong Agent - Receiving from Ping ", Number);
    // .println("[pong] ", Number);
   .wait(1000); // Wait 1 second (1000 milliseconds)
    NewElapsedTime = ElapsedTime + 1000;
    !!perform_tasks(NewElapsedTime).

//+!perform_tasks(ElapsedTime) : ElapsedTime >= 60000 <- .none.
