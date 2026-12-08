/**
 *
 */
/**
 *
 */
module labs {
    requires java.desktop;
    requires org.junit.jupiter.api;
    requires gson;
    requires java.sql;

    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;

    opens lab12 to gson;
    opens lab14a to com.fasterxml.jackson.databind;
    opens lab14b to com.fasterxml.jackson.databind;
}