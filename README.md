# JavaDice_StreetCraps
-----------------------------------------------------------------------------------------------------------------------------------------------
#Street Craps Rules:
-----------------------------------------------------------------------------------------------------------------------------------------------
The Roller: Everyone rolls two dice. The highest roll becomes the "Roller". Ties re-roll until a winner is decided.
The Bets: The Roller sets the bet amount. All other players must collectively match that bet.

The Come Out Roll:
Roller bets on "Pass" (aiming for 7 or 11).
Others bet on "Crap" (aiming for 2, 3, or 12).

The Point: If the first roll is NOT a 7, 11, 2, 3, or 12, the rolled number becomes "The Point".
Rolling for the Point:
Pass bets now win if the Roller hits the Point before rolling a 7.
Crap bets (7 Out) now win if the Roller hits a 7 before the Point.

The Payout: Winner takes the pot (doubling their money). If the crowd wins, they split the Roller's money.

#Documentation:
-----------------------------------------------------------------------------------------------------------------------------------------------
[https://docs.google.com/document/d/13XEYT8qo7IFgoa5FJq1foFczAt040_LlhGQUNYYXZPU/edit?usp=sharing]([url](https://docs.google.com/document/d/13XEYT8qo7IFgoa5FJq1foFczAt040_LlhGQUNYYXZPU/edit?usp=sharing))
<img width="634" height="457" alt="image" src="https://github.com/user-attachments/assets/5d9fadde-4b5b-4165-9fbb-7f1d66609799" />

#The Blueprint:
-----------------------------------------------------------------------------------------------------------------------------------------------
1. The objective of the game is to roll a favorable number on your dice. However, that number may change as time progresses through the game. Initially, the Roller wins if they roll a 7 or an 11 and the Others win if they roll a 2, 3, or 12. If neither of the numbers are rolled on the first roll, the number rolled becomes the new "Point". Now, the Roller must attempt to roll the Point before they roll a 7, or else, they lose the round and the Others win.
2. In the first section of the game, a player can win if they roll their favorable numbers, which are a 7 or an 11 for the Roller and a 2, 3, or 12 for the Others. If neither of the numbers are rolled in the first section, the game moves on to the second section where the Point must be rolled before a 7 instead. If the Roller rolls the Point before they roll a 7, they win. Otherwise, the Others win.
3. In order to build Street Craps, an abundance of while loops and conditional statements must be used. The while loops allow the user to keep rolling until they roll a win or loss. On the other hand, the conditional statements allow the program to check whether the Roller has rolled an important number.
4. De Morgan's Law applies to the logic in the second section where the program must check if the Roller has rolled either the Point or a 7. Instead of !(CurrentRoll == newPoint) && !(currentRoll == 7), De Morgan's law is applied to simplify the conditional statement to: !((currentRoll == newPoint) || (currentRoll == 7))
5. <img width="633" height="234" alt="image" src="https://github.com/user-attachments/assets/6db1929d-de2c-4aa7-a2d1-0c465e127f25" />

#Demonstration Video:
-----------------------------------------------------------------------------------------------------------------------------------------------
https://github.com/user-attachments/assets/a6145a11-d46a-4c43-9e76-d0dabb3adaaa
