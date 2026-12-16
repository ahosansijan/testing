package constants;

import lombok.Getter;

@Getter
public enum MainPageNavigation {
    FORM_AUTHENTICATION("Form Authentication");


    public final String label;

    MainPageNavigation(String label) {
        this.label = label;
    }
}
