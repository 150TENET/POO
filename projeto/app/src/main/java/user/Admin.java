package user;

import place.*;
import devices.*;

public class Admin extends User 
{

    public Admin( String email, String password) 
    {
        super(email, password);
    }

    @Override
    public String getTipo() { return "Administrador"; }
}