# Javatraining

Prep entretien Java : **problemes classiques avec solution optimale commentee**, plus une **session Q&A** (questions les plus posees et pieges).

Les fichiers a la racine (`anagrams`, `palindrome`, `java.lang.Exception`) sont les premiers brouillons. Les versions proprement expliquees sont dans `problems/`.

## Session questions / pieges

Lire et repondre a voix haute :

- [interview/QUESTIONS_ENTRETIEN_JAVA.md](interview/QUESTIONS_ENTRETIEN_JAVA.md)

## Problemes (solution optimale)

Chaque fichier : enonce, complexite, pieges d'entretien, code commente, `main` de demo.

### Tableaux / two pointers

| Fichier | Idee cle | Complexite |
|---|---|---|
| [TwoSum.java](problems/arrays/TwoSum.java) | HashMap complementaire | O(n) |
| [ContainsDuplicate.java](problems/arrays/ContainsDuplicate.java) | HashSet | O(n) |
| [BestTimeToBuySellStock.java](problems/arrays/BestTimeToBuySellStock.java) | min + profit | O(n) |
| [MaximumSubarray.java](problems/arrays/MaximumSubarray.java) | Kadane | O(n) |
| [ContainerWithMostWater.java](problems/arrays/ContainerWithMostWater.java) | two pointers | O(n) |
| [ThreeSum.java](problems/arrays/ThreeSum.java) | tri + two pointers | O(n^2) |
| [ProductExceptSelf.java](problems/arrays/ProductExceptSelf.java) | prefixe / suffixe | O(n) |
| [MoveZeroes.java](problems/arrays/MoveZeroes.java) | write index | O(n) |
| [MergeIntervals.java](problems/arrays/MergeIntervals.java) | tri par debut | O(n log n) |
| [TrappingRainWater.java](problems/arrays/TrappingRainWater.java) | two pointers | O(n) |

### Chaines

| Fichier | Idee cle | Complexite |
|---|---|---|
| [ValidAnagram.java](problems/strings/ValidAnagram.java) | frequences 26 | O(n) |
| [ValidPalindrome.java](problems/strings/ValidPalindrome.java) | two pointers | O(n) |
| [LongestSubstringWithoutRepeating.java](problems/strings/LongestSubstringWithoutRepeating.java) | sliding window | O(n) |
| [GroupAnagrams.java](problems/strings/GroupAnagrams.java) | cle triee | O(n k log k) |
| [FirstUniqueCharacter.java](problems/strings/FirstUniqueCharacter.java) | 2 passes freq | O(n) |
| [ReverseInteger.java](problems/strings/ReverseInteger.java) | overflow avant *10 | O(log n) |

### Listes chainees

| Fichier | Idee cle |
|---|---|
| [ReverseLinkedList.java](problems/linkedlist/ReverseLinkedList.java) | 3 pointeurs |
| [MergeTwoSortedLists.java](problems/linkedlist/MergeTwoSortedLists.java) | dummy node |
| [LinkedListCycle.java](problems/linkedlist/LinkedListCycle.java) | Floyd tortue / lievre |
| [RemoveNthFromEnd.java](problems/linkedlist/RemoveNthFromEnd.java) | gap de n |

### Arbres

| Fichier | Idee cle |
|---|---|
| [InvertBinaryTree.java](problems/trees/InvertBinaryTree.java) | swap recursif |
| [MaxDepthBinaryTree.java](problems/trees/MaxDepthBinaryTree.java) | 1 + max(L, R) |
| [SameTree.java](problems/trees/SameTree.java) | structure + valeurs |
| [ValidateBST.java](problems/trees/ValidateBST.java) | intervalle min/max |
| [LevelOrderTraversal.java](problems/trees/LevelOrderTraversal.java) | BFS, size du niveau |
| [LowestCommonAncestor.java](problems/trees/LowestCommonAncestor.java) | DFS split / BST walk |

### Piles / design

| Fichier | Idee cle |
|---|---|
| [ValidParentheses.java](problems/stacks/ValidParentheses.java) | stack ouvrants |
| [MinStack.java](problems/stacks/MinStack.java) | 2e pile des mins |
| [QueueUsingStacks.java](problems/stacks/QueueUsingStacks.java) | deverser in -> out |
| [LRUCache.java](problems/design/LRUCache.java) | HashMap + liste double |
| [Singleton.java](problems/design/Singleton.java) | enum / holder / DCL volatile |
| [ProducerConsumer.java](problems/java/ProducerConsumer.java) | wait/notify + while |

### Recherche / heap

| Fichier | Idee cle |
|---|---|
| [BinarySearch.java](problems/search/BinarySearch.java) | mid anti-overflow |
| [SearchRotatedSortedArray.java](problems/search/SearchRotatedSortedArray.java) | moitie triee |
| [KthLargestElement.java](problems/search/KthLargestElement.java) | heap k / quickselect |
| [TopKFrequentElements.java](problems/search/TopKFrequentElements.java) | bucket sort |

### DP / graphes / Java

| Fichier | Idee cle |
|---|---|
| [ClimbingStairs.java](problems/dp/ClimbingStairs.java) | Fibonacci O(1) espace |
| [HouseRobber.java](problems/dp/HouseRobber.java) | max(prev, prev2+x) |
| [CoinChange.java](problems/dp/CoinChange.java) | DP unbounded (greedy faux) |
| [UniquePaths.java](problems/dp/UniquePaths.java) | dp ligne |
| [WordBreak.java](problems/dp/WordBreak.java) | dp prefixe + dict |
| [JumpGame.java](problems/dp/JumpGame.java) | farthest greedy |
| [NumberOfIslands.java](problems/graphs/NumberOfIslands.java) | DFS noie l'ile |
| [FizzBuzz.java](problems/java/FizzBuzz.java) | Fizz puis Buzz, pas %3 d'abord seul |
| [StaticInitializerBlock.java](problems/java/StaticInitializerBlock.java) | bloc static + B,H > 0 |

### HackerRank — Interview Preparation Kit + Java

Les epreuves les plus tombees en coding game / screening (HackerRank). Un fichier = un probleme, `main` de demo sans Scanner.

| Fichier | Idee cle |
|---|---|
| [Warmup.java](problems/hackerrank/Warmup.java) | diagonal, plusMinus, miniMax (long), 12AM=00 |
| [SockMerchant.java](problems/hackerrank/SockMerchant.java) | HashMap count/2 |
| [CountingValleys.java](problems/hackerrank/CountingValleys.java) | altitude, U qui ramene a 0 |
| [JumpingOnClouds.java](problems/hackerrank/JumpingOnClouds.java) | greedy +2 si possible |
| [RepeatedString.java](problems/hackerrank/RepeatedString.java) | n/len * a + reste (**n en long**) |
| [HourglassSum.java](problems/hackerrank/HourglassSum.java) | 16 sabliers, max init MIN_VALUE |
| [LeftRotation.java](problems/hackerrank/LeftRotation.java) | reverse 3 fois, O(1) espace |
| [NewYearChaos.java](problems/hackerrank/NewYearChaos.java) | bribes, scan 2 voisins |
| [MinimumSwaps2.java](problems/hackerrank/MinimumSwaps2.java) | cycles d'une permutation |
| [ArrayManipulation.java](problems/hackerrank/ArrayManipulation.java) | **difference array** + prefixe |
| [SparseArrays.java](problems/hackerrank/SparseArrays.java) | HashMap equals exact |
| [RansomNote.java](problems/hackerrank/RansomNote.java) | comptes, **case-sensitive** |
| [TwoStrings.java](problems/hackerrank/TwoStrings.java) | 1 lettre commune suffit |
| [SherlockAndAnagrams.java](problems/hackerrank/SherlockAndAnagrams.java) | signatures O(n^2), C(c,2) |
| [CountTriplets.java](problems/hackerrank/CountTriplets.java) | 2 maps left/right, long |
| [FrequencyQueries.java](problems/hackerrank/FrequencyQueries.java) | valueToFreq + freqToCount |
| [MakingAnagrams.java](problems/hackerrank/MakingAnagrams.java) | sum \|freqA-freqB\| |
| [AlternatingCharacters.java](problems/hackerrank/AlternatingCharacters.java) | consecutifs identiques |
| [SherlockValidString.java](problems/hackerrank/SherlockValidString.java) | 1 ou 2 frequences |
| [CommonChild.java](problems/hackerrank/CommonChild.java) | LCS, 2 lignes |
| [SuperReducedString.java](problems/hackerrank/SuperReducedString.java) | stack paires |
| [CamelCase.java](problems/hackerrank/CamelCase.java) | 1 + majuscules |
| [Pangrams.java](problems/hackerrank/Pangrams.java) | 26 lettres |
| [LargestRectangle.java](problems/hackerrank/LargestRectangle.java) | stack histogramme |
| [IceCreamParlor.java](problems/hackerrank/IceCreamParlor.java) | Two Sum 1-based |
| [Pairs.java](problems/hackerrank/Pairs.java) | set + x+k |
| [FraudulentActivityNotifications.java](problems/hackerrank/FraudulentActivityNotifications.java) | counting sort fenetre 0..200 |
| [Candies.java](problems/hackerrank/Candies.java) | 2 passes, max(left,right) |
| [Abbreviation.java](problems/hackerrank/Abbreviation.java) | DP, majuscule non supprimable |
| [MaxArraySum.java](problems/hackerrank/MaxArraySum.java) | House Robber + vide=0 |
| [RoadsAndLibraries.java](problems/hackerrank/RoadsAndLibraries.java) | composantes, min(s*lib, 1 lib + routes) |
| [JourneyToTheMoon.java](problems/hackerrank/JourneyToTheMoon.java) | paires entre composantes |
| [ConnectedCellInGrid.java](problems/hackerrank/ConnectedCellInGrid.java) | DFS **8**-connectivity |
| [RecursiveDigitSum.java](problems/hackerrank/RecursiveDigitSum.java) | digital root, pas n*k en string |
| [PowerSum.java](problems/hackerrank/PowerSum.java) | backtracking puissances distinctes |
| [ContactsTrie.java](problems/hackerrank/ContactsTrie.java) | trie + compteur prefixe |
| [FindMergePoint.java](problems/hackerrank/FindMergePoint.java) | pointeurs croises |
| [Java1DArrayGame.java](problems/hackerrank/Java1DArrayGame.java) | DFS + visited, leap |
| [JavaDequeue.java](problems/hackerrank/JavaDequeue.java) | sliding window distincts |
| [JavaPriorityQueue.java](problems/hackerrank/JavaPriorityQueue.java) | CGPA desc, nom, id |
| [JavaComparator.java](problems/hackerrank/JavaComparator.java) | score desc puis nom |
| [JavaStringTokens.java](problems/hackerrank/JavaStringTokens.java) | split `[^A-Za-z]+`, token vide |
| [DuplicateWords.java](problems/hackerrank/DuplicateWords.java) | regex `\\b(\\w+)(?:\\W+\\1\\b)+` |
| [TagContentExtractor.java](problems/hackerrank/TagContentExtractor.java) | `<(.+)>([^<]+)</\\1>` |
| [ExtraLongFactorials.java](problems/hackerrank/ExtraLongFactorials.java) | BigInteger, 21! overflow long |
| [ClimbingTheLeaderboard.java](problems/hackerrank/ClimbingTheLeaderboard.java) | uniques + two pointers |
| [NonDivisibleSubset.java](problems/hackerrank/NonDivisibleSubset.java) | restes r vs k-r |
| [BiggerIsGreater.java](problems/hackerrank/BiggerIsGreater.java) | next_permutation |
| [Encryption.java](problems/hackerrank/Encryption.java) | grille sqrt, lecture colonnes |
| [SherlockAndArray.java](problems/hackerrank/SherlockAndArray.java) | left == total-left-a[i] |
| [GreedyFlorist.java](problems/hackerrank/GreedyFlorist.java) | prix DESC, multi = 1+i/k |
| [MaxMin.java](problems/hackerrank/MaxMin.java) | tri + fenetre k |
| [Primality.java](problems/hackerrank/Primality.java) | 6k±1, 1 pas premier |
| [FormingMagicSquare.java](problems/hackerrank/FormingMagicSquare.java) | 8 carres magiques 3x3 |

### CodinGame (selection / tutoriel)

| Fichier | Idee cle |
|---|---|
| [Temperatures.java](problems/codingame/Temperatures.java) | plus proche de 0, tie-break **positif** |
| [HorseRacingDuals.java](problems/codingame/HorseRacingDuals.java) | tri, min ecart voisins |
| [ChuckNorrisUnary.java](problems/codingame/ChuckNorrisUnary.java) | 7 bits ASCII, plages 0/00 |
| [ShadowsOfTheKnight.java](problems/codingame/ShadowsOfTheKnight.java) | binary search 2D, bornes exclusives |
| [MimeType.java](problems/codingame/MimeType.java) | dernier `.`, casse, `file.` = UNKNOWN |

## Compiler / lancer un exercice

Les classes n'ont pas de `package` : compiler **dans le dossier du fichier** (et le dossier des dependances `ListNode` / `TreeNode` si besoin).

```bash
# exemple autonome
javac problems/arrays/TwoSum.java && java -cp problems/arrays TwoSum

# liste chainee (besoin de ListNode)
javac problems/linkedlist/*.java && java -cp problems/linkedlist ReverseLinkedList

# arbres
javac problems/trees/*.java && java -cp problems/trees InvertBinaryTree
```

Tout compiler :

```bash
./compile-all.sh
```

Java 17+ recommande (`Map.of`, `List.of`, records cites dans la session Q&A).
