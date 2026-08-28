package gemini;

import gemini.model.AbstractScienceObserver;

public class ScienceObserver extends AbstractScienceObserver {

    public String toString() {
        return getFirstName() + " " + getLastName();
    }

}