!start.
+!start <- !print_numbers(1, 550).
+!print_numbers(X, N) : X <= N <- .print("Agent10 Counter=", X);
	.wait(50); 
    !!print_numbers(X + 1, N).
+!print_numbers(_, _) <-

 mylib.tiac(260000,X);.	