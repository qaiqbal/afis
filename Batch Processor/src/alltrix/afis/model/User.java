// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis.model;

public class User
{
    String name;
    String password;
    String email;
    int id;
    
    public int getId() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public void setEmail(final String email) {
        this.email = email;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public void setPassword(final String password) {
        this.password = password;
    }
    
    public boolean validPasswd(final String pass) {
        return this.password.equalsIgnoreCase(pass);
    }
}
