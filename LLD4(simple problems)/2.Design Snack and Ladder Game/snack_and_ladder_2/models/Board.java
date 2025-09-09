package models;

import lombok.Getter;
import lombok.Setter;

import java.util.Random;

@Getter
@Setter
public class Board {

   private Cell[][] board;
   private  int size;
    public Board(int boardSize,int snacks,int ladders) {
        board=new Cell[boardSize][boardSize];
        size=boardSize;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j]=new Cell();
            }
        }

        addLadders(ladders);
        addSnacks(snacks);

    }

    public boolean hasSnack(int pos){

        int row=size-1-pos/size;
        int col=-1;
        if((pos/size)%2==0){
            col=pos%size;
        }
        else{
            col=(size-1-pos%size);
        }

        return board[row][col].getSnack()!=null;


    }

    public boolean hasLadder(int pos){

        int row=size-1-pos/size;
        int col=-1;
        if((pos/size)%2==0){
            col=pos%size;
        }
        else{
            col=(size-1-pos%size);
        }

        return board[row][col].getLadder()!=null;


    }



    public int[] getrowCol(int pos){
        int [] cords=new int[2];
        cords[0]=size-1-pos/size;
        if((pos/size)%2==0){
          cords[1]=pos%size;
        }
        else{
            cords[1]=(size-1-pos%size);
        }


        return cords;
    }


    private void addSnacks(int snacks){

        Random r = new Random();
        int low = 1;
        int high = size*size-1;
        while(snacks>0){

            int start = r.nextInt(high-low) + low;
            int end=  r.nextInt(high-low) + low;


         int[]startcords=getrowCol(start);
         int[]endcords=getrowCol(end);

         if(startcords[0]>=endcords[0]){
           continue;
         }
         else if(board[startcords[0]][startcords[1]].getSnack()!=null ||
            board[startcords[0]][startcords[1]].getLadder()!=null ||
                 board[endcords[0]][endcords[1]].getLadder()!=null ||
                 board[endcords[0]][endcords[1]].getSnack()!=null){
             continue;
         }
         else{
             Snack snack=new Snack(start,end);
             System.out.println("Snack created "+start+" "+end+" pos cordinats is startpoint= "+ startcords[0]+" "+startcords[1]+" endpoint= "+endcords[0]+" "+endcords[1]);
             Cell cell=board[startcords[0]][startcords[1]];
             cell.setSnack(snack);
         }

            snacks--;
        }

    }


    private void addLadders(int ladders){

        Random r = new Random();
        int low = 1;
        int high = size*size-1;
        while(ladders>0){

            int start = r.nextInt(high-low) + low;
            int end=  r.nextInt(high-low) + low;


            int[]startcords=getrowCol(start);
            int[]endcords=getrowCol(end);

            if(startcords[0]<=endcords[0]){
                continue;
            }
            else if(board[startcords[0]][startcords[1]].getSnack()!=null ||
                    board[startcords[0]][startcords[1]].getLadder()!=null ||
                    board[endcords[0]][endcords[1]].getLadder()!=null ||
                    board[endcords[0]][endcords[1]].getSnack()!=null){
                continue;
            }
            else{
                Ladder ladder=new Ladder(start,end);
                Cell cell=board[startcords[0]][startcords[1]];
                System.out.println("Ladder created "+start+" "+end+" pos cordinats is startpoint= "+ startcords[0]+" "+startcords[1]+" endpoint= "+endcords[0]+" "+endcords[1]);
                cell.setLadder(ladder);
            }
            ladders--;
        }

    }

    public void displayBoard() {
        for(int i=0;i<size;i++){

            for(int j=0;j<size;j++){
                System.out.print("|");
                if(board[i][j].getSnack()!=null){
                    System.out.print(" & ");
                }
                else if(board[i][j].getLadder()!=null){
                    System.out.print(" # ");
                }
                else{
                    System.out.print("  ");
                }
                System.out.print("|");
            }
            System.out.println();
        }
    }
}
