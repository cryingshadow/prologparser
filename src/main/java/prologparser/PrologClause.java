package prologparser;

import java.util.*;

public record PrologClause(PrologTerm head, Optional<PrologTerm> body) implements Comparable<PrologClause> {

    @Override
    public int compareTo(final PrologClause o) {
        final int compare = this.head().compareTo(o.head());
        if (compare != 0) {
            return compare;
        }
        if (this.body().isEmpty()) {
            if (o.body().isEmpty()) {
                return 0;
            }
            return -1;
        }
        if (o.body().isEmpty()) {
            return 1;
        }
        return this.body().get().compareTo(o.body().get());
    }

    @Override
    public String toString() {
        if (this.body.isEmpty()) {
            return String.format("%s.", this.head.toString());
        }
        return String.format("%s :- %s.", this.head.toString(), this.body.get().toString());
    }

}
