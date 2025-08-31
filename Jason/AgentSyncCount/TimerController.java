import jason.asSyntax.*;
import jason.bb.*;
import java.util.Iterator;


public class TimerController {

    public static void main(String[] args) {
        try {
            // Create a belief base instance
            BeliefBase bb = new DefaultBeliefBase();

            // Mocking up X value for demonstration
            int X = 1;

            // Create a term from the integer X
            Term term = new NumberTermImpl(X);

            // Create a literal with the term
            Literal literal = Literal.parseLiteral("X(" + X + ")");

            // Add the literal to the belief base
            bb.add(literal);

            // Retrieve literals from the belief base
            Iterator<Literal> literals = bb.iterator();
            while (literals.hasNext()) {
                Literal nextLiteral = literals.next();
                Term[] terms = nextLiteral.getTermsArray();
                for (Term t : terms) {
                    if (t.isNumeric()) {
                        System.out.println("X value: " + ((NumberTerm) t).solve()); // Print numeric term value
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
