// Agent agentA

/* Initial goals */
!start.

/* Plans */
+!start <- 
    .println("AgentA started");
    !execute_tasks(1, 0).

/* Execute All Tasks */
+!execute_tasks(TaskId, Count) : TaskId == 1 <- 
    .println("Task 1 - Even Numbers till 100");
    !print_even_numbers(2);
    !execute_tasks(2, Count + 1).

+!execute_tasks(TaskId, Count) : TaskId == 2 <- 
    .println("Task 2 - Multiplication of 2 table");
    !print_table(2, 1);
    !execute_tasks(3, Count + 1).

+!execute_tasks(TaskId, Count) : TaskId == 3 <- 
    .println("Task 3 - Print Numbers till 300");
    !print_numbers(1);
    !execute_tasks(4, Count + 1).

+!execute_tasks(TaskId, Count) : TaskId == 4 <- 
    .println("Task 4 - Multiplication of 4 table");
    !print_table(4, 1);
    !execute_tasks(5, Count + 1).

+!execute_tasks(TaskId, Count) : TaskId == 5 <- 
    .println("Task 5 - Arithmetic Operations up to 500");
    !arithmetic_operations(1);
    !print_task_count(Count + 1).

/* Print Task Count */
+!print_task_count(Count) <- 
    .println("Goal count: ", Count).

/* Task 1 ----- Print Even numbers till 100 */
+!print_even_numbers(N) : N <= 100 <- 
    .println(N);
    NextN = N + 2;
    !print_even_numbers(NextN).
+!print_even_numbers(N) : N > 100 <- true.

/* Task 2 ----- Print table of M from 1 to 200 */
+!print_table(M, N) : N <= 200 <- 
    Result = M * N;
    .println(M, " x ", N, " = ", Result);
    NextN = N + 1;
    !print_table(M, NextN).
+!print_table(_, N) : N > 200 <- true.

/* Task 3 ----- Print numbers till 300 */
+!print_numbers(N) : N <= 300 <- 
    .println(N);
    NextN = N + 1;
    !print_numbers(NextN).
+!print_numbers(N) : N > 300 <- true.

/* Task 4 ----- Print table of M from 1 to 400 */
+!print_table(M, N) : N <= 400 <- 
    Result = M * N;
    .println(M, " x ", N, " = ", Result);
    NextN = N + 1;
    !print_table(M, NextN).
+!print_table(_, N) : N > 400 <- true.

/* Task 5 ----- Perform arithmetic operations on numbers up to 500 */
+!arithmetic_operations(N) : N <= 500 <- 
    Addition = N + N;
    Multiplication = N * N;
    Subtraction = N - N;
    Division = N / N; // Assuming N is not zero
    .println("For ", N, ": Addition=", Addition, ", Multiplication=", Multiplication, ", Subtraction=", Subtraction, ", Division=", Division);
    NextN = N + 1;
    !arithmetic_operations(NextN).
+!arithmetic_operations(N) : N > 500 <- true.

/* Stop MAS */
+!stop_mas <- 
    .println("Stopping MAS");
    stop.