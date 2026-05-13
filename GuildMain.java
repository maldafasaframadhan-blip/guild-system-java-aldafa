public class GuildMain {

    public static void main(String[] args) {

        // Upcasting: object Hacker dan Cyborg disimpan ke array Agent
        Agent[] guildAgents = {
            new Hacker("ZeroX", 100),
            new Cyborg("Titan-9", 150)
        };

        System.out.println("=== ULTIMATE SKILL ===");

        // Loop untuk polymorphism
        for (Agent agent : guildAgents) {

            // Memanggil method sesuai object aslinya
            agent.ultimateSkill();

            // Mengecek apakah object adalah Hacker
            if (agent instanceof Hackable) {

                // Downcasting
                Hackable hackerAgent = (Hackable) agent;

                // Memanggil method interface
                hackerAgent.bypassFirewall();
            }

            System.out.println();
        }

        System.out.println("=== SIMULASI DAMAGE ===");

        try {

            // Menyerang agent hingga HP minus
            guildAgents[0].setHp(-50);

        } catch (DeadAgentException e) {

            // Menangkap custom exception agar program tidak crash
            System.out.println("Exception Tertangkap: " + e.getMessage());
        }

        System.out.println("Program selesai tanpa error.");
    }
}