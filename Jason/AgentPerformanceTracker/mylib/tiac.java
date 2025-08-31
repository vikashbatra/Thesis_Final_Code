package mylib;

import jason.*;
import jason.asSemantics.*;
import jason.asSyntax.*;

public class tiac extends ConcurrentInternalAction {

    @Override
    public Object execute(final TransitionSystem ts, final Unifier un, final Term[] args) throws Exception {
        ts.getAg().getLogger().info("executing internal action 'mylib.tiac'");

        final String key = suspendInt(ts, "tia", 2700000);

        // Measure start time
        final long startTime = System.currentTimeMillis();

        new Thread() {
            public void run() {
                int arg = 0;
                try {
                    arg = (int)((NumberTerm)args[0]).solve();
                } catch (NoValueException e1) {
                    e1.printStackTrace();
                }

                VarTerm result = (VarTerm)args[1];

               // ts.getAg().getLogger().info("running tiac thread for argument " + arg + "....");
				  

                try {
                    sleep(arg);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                ts.getAg().getLogger().info("finished tiac thread....");

                // Measure end time
                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;
                ts.getAg().getLogger().info("Execution time: " + duration + " ms");

                un.unifies(result, ASSyntax.createNumber(arg * 1.618));

                resumeInt(ts, key);
            }
        }.start();

        return true;
    }

    @Override
    public void timeout(TransitionSystem ts, String intentionKey) {
        ts.getAg().getLogger().info("timeout!!!!");
        failInt(ts, intentionKey);
    }

}
