# restaurant-finder
## Requirements questions
1. Are user coordinates always integer? - Assume they could be with floating point.
2. Are restraunt coordinates always integer? - Assume yes.

## Selected data structures:
- HashMap for search by id (O(1) search complexity)
- TreeMap for coordinates range search (O(logN) search complexity)

## Search algorithm
As all restaurants are placed on line x=y,
user see the restaurant if (r - x)² + (r - y)² ≤ r²,
where r - restaurant coordinate, x and y - user coordinate.
Solution of this quadratic inequality gives a range of visible restaurant coordinates.