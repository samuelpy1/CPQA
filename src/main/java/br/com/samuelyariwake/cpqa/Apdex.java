// Nome: Samuel Patrick Yariwake
// RM: 556461

package br.com.samuelyariwake.cpqa;

public class Apdex {
    
    public float calcApdex(int satisfied, int tolerating, int total) {
        return (satisfied + (tolerating / 2.0f)) / total; 
    }
    
}
