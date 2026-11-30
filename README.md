# PennyWise

A console budget planner written in Java for students. You set a total budget, split it across categories, record what you spend, and your data is saved so it is still there the next time you run the program.

## Features

- Set up a budget by entering a total and giving an amount to each category
- An amount bigger than what is left is rejected, and the remaining balance is shown after every category
- Whatever is left after the last category goes to Savings
- Edit a category later without going over the total budget
- Record expenses as you spend
- View a summary of your budget
- Saves to budget_data.txt after every change and loads your last budget when the program starts

The categories are rent or boarding house, food, bills, transportation, school needs, savings, emergency fund, and personal and fun.

## Requirements

- A recent Java JDK (17 or newer is recommended)

## How to run

Open a terminal in the project folder, then run these two commands.

```
javac *.java
java BudgetPlanner
```

The first time you run it, PennyWise goes straight to budget setup. After that you will see the main menu.

## How to use

Type the number of the option and press Enter.

1. Set up budget
2. View summary
3. Edit a category
4. Record an expense
5. Exit

## Project files

| File | What it does |
|---|---|
| BudgetPlanner.java | The main program and menu loop. It also handles budget setup and editing a category |
| Budget.java | Holds the total budget and the amount for each category |
| DataStorage.java | Saves and loads the budget |
| InputHelper.java | Shows the menu, reads what the user types, and shows the summary |
| ExpenseTracker.java | Records expenses |

## Screenshot

Add a screenshot of the menu here.

## Team

- Dex Sears P. Bucane
- Marl Rafael A. Costan
- Louise Jade R. Pomicpic
- Trisha Sophia I. Tutor
