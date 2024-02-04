package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.proccesesData.Singable;

public abstract class Report extends Singable {
    public Report() {
        super(0);
    }
    /*
    V každém bodě životního cyklu potraviny lze získat věrohodné informace o tom,
     přes jaké parties potravina prošla a jaké operaci s ní provedly.
      Systém umožňuje tyto informace vygenerovat ve formě reportu (textový soubor)
     */
}
