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

Java 17+ recommande (`Map.of`, `List.of`, records cites dans la session Q&A).
