# OMO-foodChain

## Project description

## Usage
TODO: For now the is no communication true terminal it will be added in the soon.

In the main class factory generates all the parties that will be participating in the food chain.
Then it starts the simulation of the food chain.
After the simulation is done the main class will print out reports

## UML
![UML](./UML.png)
will be added
## Use Case Diagram

![Use Case Diagram](diagrams/UseCaseDiagram.png)

## Design Patterns Used

In this project, we have used the following design patterns:

- **Singleton**: Used for classes like `TimeManager`, `ChannelManager` to create a universal access point to data.

- **Observer**: Implemented by interfaces `Observer`, `Observable` and a bunch of classes, which implement those interfaces. Key part of communication between classes.

- **Chain of Responsibilities**: When any `Party` creates a request for some product, `Channel` sends this request to other parties one by one until one of them accepts the request or all parties decline it. If a party wants to accept the request, but does not have the product, it may resend the request creating a chain (of responsibilities :D).

- **Strategy**: We have strategies for storing, decision making, producing, etc.

- **Bridge**: Fancy variation of strategy, which is used in production and processing. Allows us to make these processes more versatile - we can have different types of producers/processors with different types of production/processing implementation.

- **Factory Method**: Used for creation of different types producers/processors.

- **Abstract Factory**: Used for creation of all parties.

### Config
Configs are contained in the json files that are parsed later.