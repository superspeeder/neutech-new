# Plan

## Modular multiblock-like things

Inspired by both gregtech and create (so, insanity).
But instead of focusing a lot on the transfer of motion like create, or the construction of multiblock machines which do
one thing (gregtech), this will focus on the composition of multiblock components to construct setups.

# Components

## Logistics

### Item Transfer

Item transfer rates are in either stacks/t, stacks/{n} t, items/t, or items/{n} t. (might also have a number at front to
indicate number moved in an operation)
Transfer rates are based on amount moved/operation per amount of time (delay between operations).
Some item transfer methods can push but not pull. Most transfer methods can push.

Internally, transfer rates are simulated and then visuals are drawn based on the simulation (instead of tracking each item packet as it moves through the system, we track active graph edges, progress, and active process).

Some logistics considerations also include that certain processes require exact stack sizes for recipe inputs (for example, plate bending cannot work on more than one item at a time. Care must be taken to ensure that the machine isn't halted due to logistical mistakes).

| **Name** | **Transfer Rate** | **Description**     | **Pull?** | **Push?** |
|----------|-------------------|---------------------|-----------|-----------|
| Chute    | 1 stack/s         | Basic item transfer | No        | Yes       |
