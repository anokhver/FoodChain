# OMO-foodChain

## Project description

## Usage
User start the simulation and choose in milliseconds how long the simulation will last.

In the main class factory generates all the parties that will be participating in the food chain.
Then it starts the simulation of the food chain.

After the simulation is done user than can generate any report that he wants.

## Navigation through the code
Here will be described some pakages and classes of the project.
That might be hard to understand at first glance.

### Main

Main class is the entry point of the program. It is responsible for creating all the parties and starting the simulation.

### Parties package
    Stores classes for parties that are participating in the food chain.
    And classes for the instances that work with requests.
- AcceptanceStrategy:
    Basic decision starategy of request acceptance.
- Interfaces:
    Interface for all parties. And instances that work with requests.
- Processing:
     Contains everething related to proccesor party.
- Producing:
    Contains everething related to producer party.

### StatisticData package
Stores classes for certificates and reports.

### Sendable package
Stores classes for consignment and money. As they both can be send a a result of a transaction.

### Factory package
Stores classes for creating different producers and processors.

## UML
Is saved in pdf file, that you can find by this link:
[Uml_pdf](diagrams/diagram_final.pdf)

*(If you can't open it, try to download it and open with your pdf viewer, as the file big and might not be opened in browser.)*

Is created from diagram.plantuml file, that you can find by this link:
[PlantUML](diagrams/diagram.plantuml)

## Use Case Diagram

![Use Case Diagram](diagrams/UseCaseDiagram.png)

## Design Patterns Used

In this project, we have used the following design patterns:

- **Singleton**: Used for classes like `TimeManager`, `ChannelManager` to create a universal access point to data.

- **Observer**: Implemented by interfaces `Observer`, `Observable` and a bunch of classes, which implement those interfaces. Key part of communication between classes.
 
- **Chain of Responsibilities**: When any `Party` creates a request for some product, `Channel` sends this request to other parties one by one until one of them accepts the request or all parties decline it. If a party wants to accept the request, but does not have the product, it may resend the request creating a chain (of responsibilities :D).

- **Strategy**: We have strategies for storing, decision making, producing, etc.

  `StorageStrategy` is used for storing products in different conditions, `ProductionStrategy` is used for deciding how to produce a product, `AcceptanceStrategy` is used for deciding whether to accept a request or not.

- **Bridge**: Fancy variation of strategy, which is used in production and processing. Allows us to make these processes more versatile - we can have different types of producers/processors with different types of production/processing implementation.
  
   For example, `ProcessingStragy` - `ProcessingStrategyImpl` - `ProcessingInfo` -  `Processor`

- **Factory Method**: Used for creation of different types producers/processors.

  `ProducerFactory` and `ProcessorFactory` are used for creating different types of producers and processors.

- **Abstract Factory**: Used for creation of all parties.

  `AbstractPartyFactory` is used for creating all types of parties.

### Config
Configs are contained in the json files that are parsed later.