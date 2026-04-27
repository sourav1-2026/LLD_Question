package LLD_question.Parking_Lot.mine.model;

public class level {
        private String levelId;
        private String levelName;

        public String getLevelId() {
            return levelId;
        }

        public void setLevelId(String levelId) {
            this.levelId = levelId;
        }

        public String getLevelName() {
            return levelName;
        }

        public void setLevelName(String levelName) {
            this.levelName = levelName;
        }

        public level(String levelId, String levelName) {
            this.levelId = levelId;
            this.levelName = levelName;
        }
}
