package game;

import java.util.Scanner;

public class TicTacToe {
	static char[][] ch = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static char currentplayer = 'X';

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			displayboard();

			System.out.println(currentplayer + "select your row");
			int row = sc.nextInt();
			System.out.println(currentplayer + "select your col");
			int col = sc.nextInt();
			if (row < 0 || row > 2 || col < 0 || col > 2 || ch[row][col] != ' ') {
				System.out.println("invalid move");
				continue;

			}
			ch[row][col] = currentplayer;
			if (checkwinner()) {
				displayboard();
				System.out.println(currentplayer + "is winner");
				break;
			}
			if (isdraw()) {
				displayboard();
				System.out.println("Match is draw");
				break;
			}
			currentplayer = currentplayer == 'X' ? 'O' : 'X';

		}
	}

	static void displayboard() {
		System.out.println("-------");
		for (char c[] : ch) {
			System.out.print("|");

			for (char a : c) {
				System.out.print(a + "|");
			}
			System.out.println();

			System.out.println("-------");

		}

	}

	public static boolean checkwinner() {
		for (int i = 0; i <= 2; i++) {
			if (ch[i][0] == currentplayer && ch[i][1] == currentplayer && ch[i][2] == currentplayer) {
				return true;
			}
		}
		for (int i = 0; i <= 2; i++) {
			if (ch[0][i] == currentplayer && ch[1][i] == currentplayer && ch[2][i] == currentplayer) {
				return true;
			}
		}
		if (ch[0][0] == currentplayer && ch[1][1] == currentplayer && ch[2][2] == currentplayer) {
			return true;
		}
		if (ch[0][2] == currentplayer && ch[1][1] == currentplayer && ch[2][0] == currentplayer) {
			return true;
		}
		return false;

	}

	public static boolean isdraw() {
		for (int i = 0; i <= 2; i++) {
			for (int j = 0; j <= 2; j++) {
				if (ch[i][j] == ' ') {
					return false;
				}
			}
		}
		return true;

	}

}
