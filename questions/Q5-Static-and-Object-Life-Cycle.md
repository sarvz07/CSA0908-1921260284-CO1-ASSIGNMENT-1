# Q5 – Apply Static Members and Object Life Cycle (4 marks)

## Static members
`TokenGenerator.nextToken` is static because the token sequence is shared by all patients registered through this demonstration. `generateToken()` is static because it operates on the class-level sequence and does not need a TokenGenerator object.

A registered-patient count could also be static if it represents one centre. However, static data is shared by every instance of the class in the same JVM.

## Limitation with two branches
If two centre branches use the same static counter, they share one sequence. If each branch needs its own token sequence, the branch identifier must be part of the token or the sequence must be stored separately for each branch. In a multi-server deployment, a database sequence or central token service is safer than a JVM static field.

## Object life cycle
An object is created using `new`, for example `new WalkInPatient(...)`. Variables hold references to objects. When no reachable reference points to an object, it becomes eligible for garbage collection. Garbage collection timing is controlled by the JVM and cannot be guaranteed by calling `System.gc()`.

Static fields belong to the class and generally remain reachable while the class is loaded. Static collections should therefore not be used carelessly for temporary patient records.
