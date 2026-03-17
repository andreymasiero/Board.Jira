package service;
import com.board.repository.BoardRepository;
public class Board {

    public class BoardService {

        private BoardRepository repository = new BoardRepository();

        public void createBoard(String name) {

            if(name == null || name.isEmpty()){
                System.out.println("Board name cannot be empty");
                return;
            }

            try {
                repository.save(name);
                System.out.println("Board created successfully");
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        public void deleteBoard(Long id){

            try {
                repository.delete(id);
                System.out.println("Board deleted");
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

    }
}
