package cz.cvut.fel.omo.proccesesData.reports.partyReport;

import cz.cvut.fel.omo.parties.processing.ProcessingInfo;
import cz.cvut.fel.omo.proccesesData.reports.PartyInfo;

public record ProcessorRepInfo(PartyInfo generalInfo,
                               Integer processingDuration,
                               ProcessingInfo processingInfo)

{


}
