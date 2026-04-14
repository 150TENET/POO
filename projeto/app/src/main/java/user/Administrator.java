package user;

import place.*;
import devices.*;

public class Administrator extends User 
{

    public Administrator( String email, String password) 
    {
        super(email, password);
    }

    @Override
    public String getTipo() { return "Administrador"; }
}