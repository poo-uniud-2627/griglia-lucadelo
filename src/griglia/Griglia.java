// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;

import java.util.ArrayList;
import java.util.List;

/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0, dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né quella della classe.
 */
public class Griglia<T> {
    // scrivete qui i campi che vi servono
    private List<T> caselle;
    private int numRighe;
    private int numColonne;


    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if(righe < 1){
            throw new IllegalArgumentException("righe < 1");
        }
        if(colonne < 1){
            throw new IllegalArgumentException("colonne < 1");
        }
        caselle = new ArrayList<>();
        this.numRighe = righe;
        this.numColonne = colonne;

        for(int i = 0; i < righe*colonne; i++){
            caselle.add(null);
        }
    }

    /** Quante righe ha la griglia. */
    public int getRighe() {
        return numRighe;
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return numColonne;
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        return (riga < numRighe && colonna < numColonne) && (riga >= 0 && colonna >= 0);
    }

    private int getPos(int riga, int colonna){
        return (riga)*numColonne + (colonna);
    }

    /** Il valore nella casella, null se è vuota. Se la casella è fuori lancia IllegalArgumentException. */
    public T get(int riga, int colonna) {
        if(!isDentro(riga, colonna)){
            throw new IllegalArgumentException("La casella è fuori dalla griglia");
        }
        return caselle.get(getPos(riga, colonna));
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if(!isDentro(riga, colonna)){
            throw new IllegalArgumentException("La casella è fuori dalla griglia");
        }
        if(valore ==  null){
            throw new IllegalArgumentException("Il valore è null");
        }
        caselle.set(getPos(riga, colonna), valore); 
    }

    /** Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia IllegalArgumentException. */
    public void svuota(int riga, int colonna) {
        if(!isDentro(riga, colonna)){
            throw new IllegalArgumentException("La casella è fuori dalla griglia");
        }
        caselle.set(getPos(riga, colonna), null);
    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        if(!isDentro(riga, colonna)){
            throw new IllegalArgumentException("La casella è fuori dalla griglia");
        }
        return caselle.get(getPos(riga, colonna)) == null;
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
        for(int i = 0; i < numRighe*numColonne; i++){
            if(caselle.get(i) == null){
                return false;
            }
        }
        return true;
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare, cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if(riga >= numRighe || riga < 0){
            throw new IllegalArgumentException("La riga è fuori dalla griglia");
        }
        List<T> valori = new ArrayList<>();
        for(int i = 0; i < numColonne; i++){
            valori.add(get(riga, i));
        }            
        return valori;
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
        if(colonna >= numColonne || colonna < 0){
            throw new IllegalArgumentException("La colonna è fuori dalla griglia");   
        }     
        List<T> valori = new ArrayList<>();
        for(int i = 0; i < numRighe; i++){
            valori.add(get(i, colonna));
        }
        return valori;
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata, poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
    public List<List<T>> linee() {
        List<List<T>> linee = new ArrayList<>();
        for(int i = 0; i < numRighe ; i++){
            linee.add(riga(i));
        }    
        for(int i = 0; i < numColonne ; i++){
            linee.add(colonna(i));
        }
        if(numColonne != numRighe){
            return linee;
        }

        List<T> diagPrincipale = new ArrayList<>();
        List<T> diagSecondaria = new ArrayList<>();
        for (int i = 0; i < numRighe; i++) {
            diagPrincipale.add(get(i, i));
            diagSecondaria.add(get(i, numColonne - 1 - i));
        }
        linee.add(diagPrincipale);
        linee.add(diagSecondaria);

        return linee;
    }

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null se nessuno l'ha fatto.
     */
    public T tris() {
        for (List<T> linea : linee()) {
            if (linea.isEmpty()) {
                continue;
            }
            T primo = linea.get(0);
            if (primo == null) {
                continue;
            }
            boolean uguale = true;
            for (int i = 1; i < linea.size(); i++) {
                T corrente = linea.get(i);
                if (corrente == null || !primo.equals(corrente)) {
                    uguale = false;
                    break;
                }
            }
            if (uguale) {
                return primo;
            }
        }
        return null;
    }


    /** La griglia riga per riga, con un punto per le caselle vuote e i valori scritti con il loro toString. */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        return s.toString();
    }
}
