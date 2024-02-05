package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.sendable.Consignment;
import java.util.List;

public record PartyInfo(List<Consignment> consignments, int money, PartyType partyType) {}
