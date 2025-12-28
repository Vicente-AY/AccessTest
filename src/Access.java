import java.util.HashMap;

public class Access {
    HashMap<String, String> users = new HashMap<String, String>();
    public boolean validUser(String user, String pass){
        if(user == null){
            return false;
        }
        if(!Character.isLetter(user.charAt(0))) {
            return false;
        }
        if(user.length() < 7 ||  user.length() > 10){
            return false;
        }
        if(pass == null){
            return false;
        }
        if(pass.length() < 10){
            return false;
        }
        boolean tieneLetra = false;
        boolean tieneNumero = false;
        for (char c : pass.toCharArray()) {
            if (Character.isLetter(c)) {
                tieneLetra = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            }
            if (tieneLetra && tieneNumero) {
                return true;
            }
        }
        return false;
    }

    public boolean registro(String user, String pass){
        if(users.size() == 10){
            return false;
        }
        if(users.containsKey(user)){
            return false;
        }
        users.put(user, pass);
        return true;
    }
}