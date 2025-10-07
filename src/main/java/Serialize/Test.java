package Serialize;

import java.io.Serializable;

public class Test implements Serializable {
    String firstName = "Kireeti";
    transient String lastName = "Nunna";
}
