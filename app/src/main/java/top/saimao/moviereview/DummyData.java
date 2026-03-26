package top.saimao.moviereview;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import top.saimao.moviereview.database.Movie;

/*
Constructor => To initialize instance fields
Static Block => To initialize static fields
 */
public class DummyData {
    public static List<Movie> movieList;


    static {
        movieList = List.of(

                new Movie(UUID.randomUUID().toString(), "Inception",
                        "A thief steals secrets through dream-sharing technology.",
                        LocalDate.of(2010, 7, 16), 8.8,
                        "Christopher Nolan", List.of(),
                        List.of("Leonardo DiCaprio", "Joseph Gordon-Levitt", "Elliot Page"),
                        List.of("Sci-Fi", "Action", "Thriller"),
                        "https://image.tmdb.org/t/p/w500/9gk7adHYeDvHkCSEqAvQNLV5Uge.jpg",
                        "Dom Cobb is a skilled extractor who infiltrates dreams to steal secrets from the subconscious. Haunted by guilt over his wife Mal, he is unable to return home to his children. He is offered a chance at redemption by performing inception—planting an idea into someone’s mind instead of stealing one. Cobb assembles a specialized team and enters layered dream worlds where time behaves differently. As they descend deeper, the mission becomes increasingly unstable due to Cobb’s unresolved emotions. Mal’s projections sabotage their plans, blurring the line between memory and reality. The team struggles to complete the mission while staying synchronized across dream layers. In the end, Cobb returns home, but the spinning top leaves the audience questioning whether he is truly awake."
                ),

                new Movie(UUID.randomUUID().toString(), "The Dark Knight",
                        "Batman faces the Joker in Gotham City.",
                        LocalDate.of(2008, 7, 18), 9.0,
                        "Christopher Nolan", List.of(),
                        List.of("Christian Bale", "Heath Ledger", "Aaron Eckhart"),
                        List.of("Action", "Crime", "Drama"),
                        "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg",
                        "Batman continues his fight to rid Gotham of crime alongside Lieutenant Gordon and District Attorney Harvey Dent. Their efforts begin to succeed until a new criminal mastermind known as the Joker emerges. The Joker thrives on chaos and seeks to dismantle Gotham’s sense of order. Through a series of escalating attacks, he forces Batman into impossible moral dilemmas. Harvey Dent’s transformation into Two-Face symbolizes the fragile line between heroism and corruption. Batman must choose between saving individuals and preserving the greater good. The Joker manipulates everyone around him, proving that even the best intentions can be twisted. In the end, Batman takes the blame for Dent’s crimes to protect Gotham’s hope."
                ),

                new Movie(UUID.randomUUID().toString(), "Interstellar",
                        "Explorers travel through a wormhole to save humanity.",
                        LocalDate.of(2014, 11, 7), 8.7,
                        "Christopher Nolan", List.of(),
                        List.of("Matthew McConaughey", "Anne Hathaway", "Jessica Chastain"),
                        List.of("Sci-Fi", "Adventure", "Drama"),
                        "https://image.tmdb.org/t/p/w500/rAiYTfKGqDCRIIqo664sY9XZIvQ.jpg",
                        "In a future where Earth is dying, former pilot Cooper is recruited for a space mission to find a new habitable planet. Leaving behind his daughter Murph, he travels through a wormhole near Saturn with a team of scientists. They explore distant worlds where time dilation drastically affects their journey. Each decision costs them years back on Earth, deepening the emotional distance between Cooper and his family. Murph grows up determined to solve the gravitational equation needed to save humanity. As the mission reaches its limits, Cooper sacrifices himself by entering a black hole. Inside, he discovers a higher-dimensional space where he communicates with Murph across time. His actions enable humanity’s survival, and he is eventually reunited with his daughter."
                ),

                new Movie(UUID.randomUUID().toString(), "Avengers: Endgame",
                        "The Avengers assemble to reverse Thanos' snap.",
                        LocalDate.of(2019, 4, 26), 8.4,
                        "Anthony Russo", List.of("Joe Russo"),
                        List.of("Robert Downey Jr.", "Chris Evans", "Scarlett Johansson"),
                        List.of("Action", "Adventure", "Sci-Fi"),
                        "https://image.tmdb.org/t/p/w500/or06FN3Dka5tukK1e9sl16pB3iy.jpg",
                        "After Thanos wipes out half of all life, the remaining Avengers struggle to cope with their loss. Five years later, a chance discovery leads them to develop a plan involving time travel. They revisit key moments in the past to collect the Infinity Stones before Thanos can obtain them. Each character confronts their personal history and unresolved emotions during the mission. When they return, they succeed in reversing the snap, bringing everyone back. However, an alternate version of Thanos follows them into the present. A massive final battle ensues, uniting heroes from across the universe. Tony Stark ultimately sacrifices himself to defeat Thanos, saving all life but leaving a lasting legacy."
                ),

                new Movie(UUID.randomUUID().toString(), "Parasite",
                        "A poor family infiltrates a wealthy household.",
                        LocalDate.of(2019, 5, 30), 8.5,
                        "Bong Joon-ho", List.of(),
                        List.of("Song Kang-ho", "Lee Sun-kyun", "Cho Yeo-jeong"),
                        List.of("Drama", "Thriller"),
                        "https://image.tmdb.org/t/p/w500/7IiTTgloJzvGI1TAYymCfbfl3vT.jpg",
                        "The Kim family lives in poverty and struggles to survive through small jobs. An opportunity arises when the son becomes a tutor for a wealthy family, the Parks. Gradually, the Kims infiltrate the household by securing jobs for each family member through deception. Their plan seems perfect until they discover a hidden secret beneath the house. Tensions rise as another hidden family threatens their position. The story explores class divide, greed, and survival in a harsh society. Events spiral out of control during a chaotic night of violence. The aftermath leaves lives destroyed and dreams shattered, highlighting the brutal reality of inequality."
                ),

                new Movie(UUID.randomUUID().toString(), "Titanic",
                        "A love story unfolds during the Titanic disaster.",
                        LocalDate.of(1997, 12, 19), 7.9,
                        "James Cameron", List.of(),
                        List.of("Leonardo DiCaprio", "Kate Winslet"),
                        List.of("Drama", "Romance"),
                        "https://image.tmdb.org/t/p/w500/9xjZS2rlVxm8SFx8kPC3aIGCOYQ.jpg",
                        "Rose, a young aristocrat, feels trapped in her upper-class life aboard the Titanic. She meets Jack, a free-spirited artist from a lower class, and they quickly fall in love. Their relationship challenges the strict social boundaries of the time. As the ship sails, their romance blossoms despite opposition from Rose’s fiancé. Disaster strikes when the Titanic hits an iceberg, throwing everyone into chaos. Jack and Rose struggle to survive as the ship sinks into the icy ocean. In the end, Jack sacrifices himself to save Rose. She survives and carries his memory throughout her life."
                ),

                // Continue inside your List.of(...)

                new Movie(UUID.randomUUID().toString(), "The Matrix",
                        "A hacker learns about the true nature of reality.",
                        LocalDate.of(1999, 3, 31), 8.7,
                        "Lana Wachowski", List.of("Lilly Wachowski"),
                        List.of("Keanu Reeves", "Laurence Fishburne", "Carrie-Anne Moss"),
                        List.of("Sci-Fi", "Action"),
                        "https://image.tmdb.org/t/p/w500/aoiH9T3SxM6Y1A8c7gJ5N9pC7qU.jpg",
                        "Thomas Anderson, a computer programmer known as Neo, begins to question the nature of reality. He is contacted by Morpheus, who reveals that the world he knows is a simulated reality created by machines. Humanity is unknowingly trapped inside the Matrix while their bodies are used as an energy source. Neo joins a group of rebels fighting against the machines and begins training to understand his new abilities. As he learns more, he starts to believe he might be 'The One' destined to free humanity. The agents, led by Agent Smith, relentlessly pursue him to maintain control of the system. Neo ultimately embraces his role and gains control over the Matrix itself. His journey marks the beginning of humanity’s fight for liberation."
                ),

                new Movie(UUID.randomUUID().toString(), "Gladiator",
                        "A Roman general seeks revenge against a corrupt emperor.",
                        LocalDate.of(2000, 5, 5), 8.5,
                        "Ridley Scott", List.of(),
                        List.of("Russell Crowe", "Joaquin Phoenix"),
                        List.of("Action", "Drama", "History"),
                        "https://image.tmdb.org/t/p/w500/ty8TGRuvJLPUmAR1H1nRIsgwvim.jpg",
                        "Maximus, a loyal Roman general, is betrayed by Commodus after Emperor Marcus Aurelius names him as his successor. His family is murdered, and he is sold into slavery. Forced to fight as a gladiator, Maximus rises through the ranks due to his skill and leadership. He gains popularity among the people, becoming a symbol of hope and resistance. Meanwhile, Commodus rules Rome with cruelty and insecurity. Maximus eventually returns to Rome, seeking revenge and justice. His journey becomes both personal and political as he challenges the emperor’s authority. In the end, he fulfills his mission, restoring honor and freeing Rome from tyranny."
                ),

                new Movie(UUID.randomUUID().toString(), "Joker",
                        "The origin story of Gotham’s infamous villain.",
                        LocalDate.of(2019, 10, 4), 8.4,
                        "Todd Phillips", List.of(),
                        List.of("Joaquin Phoenix", "Robert De Niro"),
                        List.of("Crime", "Drama", "Thriller"),
                        "https://image.tmdb.org/t/p/w500/udDclJoHjfjb8Ekgsd4FDteOkCU.jpg",
                        "Arthur Fleck is a struggling comedian living in Gotham City while dealing with mental health issues. He is isolated, bullied, and ignored by society, which slowly pushes him toward instability. Arthur dreams of becoming a successful stand-up comedian but repeatedly faces failure and rejection. A series of violent encounters begin to awaken a darker side within him. As his life spirals out of control, he adopts the persona of the Joker. His actions unintentionally spark a movement among the oppressed citizens of Gotham. The city descends into chaos as Arthur embraces his new identity. His transformation represents the consequences of neglect and societal breakdown."
                ),

                new Movie(UUID.randomUUID().toString(), "Spider-Man: No Way Home",
                        "Spider-Man faces villains from other universes.",
                        LocalDate.of(2021, 12, 17), 8.2,
                        "Jon Watts", List.of(),
                        List.of("Tom Holland", "Zendaya", "Benedict Cumberbatch"),
                        List.of("Action", "Adventure", "Fantasy"),
                        "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg",
                        "After his identity is revealed, Peter Parker’s life turns upside down as he faces public scrutiny. Seeking help, he asks Doctor Strange to cast a spell to make everyone forget he is Spider-Man. The spell goes wrong, opening the multiverse and bringing in villains from other realities. Peter tries to help these villains instead of sending them back to their deaths. This decision leads to emotional and physical consequences. Alternate versions of Spider-Man appear, guiding Peter through his struggles. Together, they confront the villains and restore order. In the end, Peter sacrifices his identity so the world can move on safely."
                ),

                new Movie(UUID.randomUUID().toString(), "The Shawshank Redemption",
                        "Two imprisoned men bond over years of hardship.",
                        LocalDate.of(1994, 9, 23), 9.3,
                        "Frank Darabont", List.of(),
                        List.of("Tim Robbins", "Morgan Freeman"),
                        List.of("Drama"),
                        "https://image.tmdb.org/t/p/w500/q6y0Go1tsGEsmtFryDOJo3dEmqu.jpg",
                        "Andy Dufresne is sentenced to life in Shawshank prison for a crime he claims he did not commit. Inside, he forms a friendship with Red, a long-time inmate. Andy uses his financial knowledge to assist prison guards and improve conditions for inmates. Despite harsh treatment, he maintains hope and resilience over the years. Secretly, he works on a long-term escape plan. His patience and determination ultimately lead to a successful and unexpected escape. Andy exposes corruption within the prison before disappearing. The story concludes with hope as Red reunites with Andy outside prison."
                ),

                new Movie(UUID.randomUUID().toString(), "Forrest Gump",
                        "A simple man witnesses major historical events.",
                        LocalDate.of(1994, 7, 6), 8.8,
                        "Robert Zemeckis", List.of(),
                        List.of("Tom Hanks", "Robin Wright"),
                        List.of("Drama", "Romance"),
                        "https://image.tmdb.org/t/p/w500/arw2vcBveWOVZr6pxd9XTd1TdQa.jpg",
                        "Forrest Gump, a kind-hearted man with a low IQ, lives an extraordinary life without fully realizing it. He unintentionally becomes part of major historical events, from the Vietnam War to the rise of ping-pong diplomacy. Despite his simplicity, Forrest’s honesty and determination help him succeed in many areas. His life is deeply connected to Jenny, whom he loves unconditionally. Jenny struggles with her own difficult path, contrasting Forrest’s steady nature. Forrest achieves wealth and recognition but values love and friendship above all. He raises his son after Jenny’s passing, continuing his journey. His story reflects innocence, destiny, and the beauty of life."
                ),

                new Movie(UUID.randomUUID().toString(), "The Godfather",
                        "The aging patriarch of a crime dynasty transfers control to his son.",
                        LocalDate.of(1972, 3, 24), 9.2,
                        "Francis Ford Coppola", List.of(),
                        List.of("Marlon Brando", "Al Pacino"),
                        List.of("Crime", "Drama"),
                        "https://image.tmdb.org/t/p/w500/3bhkrj58Vtu7enYsRolD1fZdja1.jpg",
                        "The story follows the powerful Corleone crime family led by Vito Corleone. When he is targeted by rival gangs, his youngest son Michael becomes involved in the family business. Initially reluctant, Michael gradually embraces the violent world of organized crime. He takes decisive actions to protect his family and eliminate enemies. As power shifts, Michael becomes more ruthless and calculated. His transformation marks a loss of innocence and humanity. The family expands its influence while facing internal and external threats. In the end, Michael fully assumes his role as the new Godfather."
                ),

                new Movie(UUID.randomUUID().toString(), "The Lord of the Rings: The Fellowship of the Ring",
                        "A hobbit begins a quest to destroy the One Ring.",
                        LocalDate.of(2001, 12, 19), 8.8,
                        "Peter Jackson", List.of(),
                        List.of("Elijah Wood", "Ian McKellen", "Orlando Bloom"),
                        List.of("Fantasy", "Adventure"),
                        "https://image.tmdb.org/t/p/w500/6oom5QYQ2yQTMJIbnvbkBL9cHo6.jpg",
                        "Frodo Baggins inherits the One Ring, a powerful artifact created by the dark lord Sauron. Guided by Gandalf, he sets out to destroy it in Mount Doom. A fellowship of diverse companions joins him on the journey. They face dangerous enemies, including Ringwraiths and orcs. The burden of the ring begins to weigh heavily on Frodo. Internal conflicts arise within the group, leading to its eventual separation. Despite setbacks, Frodo continues forward with determination. The journey marks the beginning of an epic struggle against darkness."
                ),

                new Movie(UUID.randomUUID().toString(), "The Lord of the Rings: The Two Towers",
                        "The fellowship is broken but continues the fight.",
                        LocalDate.of(2002, 12, 18), 8.7,
                        "Peter Jackson", List.of(),
                        List.of("Elijah Wood", "Viggo Mortensen"),
                        List.of("Fantasy", "Adventure"),
                        "https://image.tmdb.org/t/p/w500/5VTN0pR8gcqV3EPUHHfMGnJYN9L.jpg",
                        "After the fellowship breaks, its members follow separate paths. Frodo and Sam continue toward Mordor with the help of Gollum. Aragorn, Legolas, and Gimli pursue captured hobbits and become involved in the war of Rohan. The kingdom of Rohan faces invasion by Saruman’s forces. A massive battle takes place at Helm’s Deep, testing their strength and unity. Meanwhile, Frodo struggles with the ring’s growing influence. Gollum’s dual nature creates tension and danger. The story builds toward a larger conflict across Middle-earth."
                ),

                new Movie(UUID.randomUUID().toString(), "The Lord of the Rings: The Return of the King",
                        "The final battle for Middle-earth begins.",
                        LocalDate.of(2003, 12, 17), 9.0,
                        "Peter Jackson", List.of(),
                        List.of("Elijah Wood", "Viggo Mortensen"),
                        List.of("Fantasy", "Adventure"),
                        "https://image.tmdb.org/t/p/w500/rCzpDGLbOoPwLjy3OAm5NUPOTrC.jpg",
                        "The final stage of the war against Sauron unfolds as his forces march on Gondor. Aragorn embraces his destiny as king and leads the defense of the city. Massive battles determine the fate of Middle-earth. Meanwhile, Frodo and Sam reach Mount Doom to destroy the ring. The ring’s power nearly consumes Frodo at the final moment. Gollum’s вмешательство ultimately leads to its destruction. Sauron is defeated, and peace is restored. The characters return home forever changed by their journey."
                ),

                new Movie(UUID.randomUUID().toString(), "Doctor Strange",
                        "A surgeon becomes a master of the mystic arts.",
                        LocalDate.of(2016, 11, 4), 7.5,
                        "Scott Derrickson", List.of(),
                        List.of("Benedict Cumberbatch", "Rachel McAdams"),
                        List.of("Action", "Fantasy"),
                        "https://image.tmdb.org/t/p/w500/uGBVj3bEbCoZbjjl9wTxcygko1.jpg",
                        "Dr. Stephen Strange is a brilliant but arrogant surgeon whose career ends after a car accident damages his hands. Desperate for healing, he travels to find alternative treatments. He discovers a hidden world of mystic arts under the Ancient One. Strange trains rigorously and begins to understand the manipulation of time and reality. As he grows stronger, he faces threats from dark dimensions. His intelligence and determination help him overcome powerful enemies. Strange ultimately accepts his role as a protector of Earth. His journey transforms him from selfish to selfless."
                ),

                new Movie(UUID.randomUUID().toString(), "Black Panther",
                        "The king of Wakanda must defend his nation.",
                        LocalDate.of(2018, 2, 16), 7.3,
                        "Ryan Coogler", List.of(),
                        List.of("Chadwick Boseman", "Michael B. Jordan"),
                        List.of("Action", "Adventure"),
                        "https://image.tmdb.org/t/p/w500/uxzzxijgPIY7slzFvMotPv8wjKA.jpg",
                        "T’Challa returns to Wakanda to assume the throne after his father’s death. Wakanda is a technologically advanced nation hidden from the world. T’Challa faces challenges to his rule, especially from Erik Killmonger. Killmonger seeks to use Wakanda’s power to change global oppression. Their conflict represents differing visions for the future. T’Challa must decide how Wakanda should engage with the outside world. A final battle determines the nation’s path forward. T’Challa ultimately chooses a more open and responsible leadership."
                ),

                new Movie(UUID.randomUUID().toString(), "Dune",
                        "A noble family becomes embroiled in a war for a desert planet.",
                        LocalDate.of(2021, 10, 22), 8.0,
                        "Denis Villeneuve", List.of(),
                        List.of("Timothée Chalamet", "Zendaya", "Oscar Isaac"),
                        List.of("Sci-Fi", "Adventure"),
                        "https://image.tmdb.org/t/p/w500/d5NXSklXo0qyIYkgV94XAgMIckC.jpg",
                        "Paul Atreides travels to the desert planet Arrakis with his noble family. Arrakis is the only source of a valuable resource called spice. Political betrayal leads to the destruction of his family. Paul survives and begins to understand his unique destiny. He forms alliances with the native Fremen people. As he adapts to their culture, he grows into a leader. His visions guide him toward a larger purpose. The story sets the stage for a greater conflict and transformation."
                ),

                new Movie(UUID.randomUUID().toString(), "Top Gun: Maverick",
                        "Maverick returns to train a new generation of pilots.",
                        LocalDate.of(2022, 5, 27), 8.3,
                        "Joseph Kosinski", List.of(),
                        List.of("Tom Cruise", "Miles Teller", "Jennifer Connelly"),
                        List.of("Action", "Drama"),
                        "https://image.tmdb.org/t/p/w500/62HCnUTziyWcpDaBO2i1DX17ljH.jpg",
                        "Pete 'Maverick' Mitchell returns to Top Gun as an instructor after decades of service. He trains a new generation of elite pilots for a dangerous mission. Among them is the son of his late friend Goose, creating emotional tension. Maverick struggles with his past and his role as a mentor. The mission requires precision, teamwork, and sacrifice. As training progresses, the pilots grow under his guidance. The final mission tests their limits and trust in each other. Maverick proves that experience and courage still matter in modern combat."
                ),
                // Add these AFTER your existing movies

                new Movie(UUID.randomUUID().toString(), "Oppenheimer",
                        "The story of the man behind the atomic bomb.",
                        LocalDate.of(2023, 7, 21), 8.6,
                        "Christopher Nolan", List.of(),
                        List.of("Cillian Murphy", "Emily Blunt", "Robert Downey Jr."),
                        List.of("Biography", "Drama", "History"),
                        "https://image.tmdb.org/t/p/w500/8Gxv8gSFCU0XGDykEGv7zR1n2vY.jpg",
                        "J. Robert Oppenheimer leads the Manhattan Project, racing to develop the atomic bomb during World War II. As the project progresses, he struggles with the moral implications of his work. The successful test marks a turning point in history, but also in Oppenheimer’s life. He becomes both celebrated and feared for his role in creating such a destructive weapon. Political tensions rise as he faces scrutiny over his past and beliefs. His relationships and reputation begin to unravel under pressure. The story explores genius, ambition, and guilt. Oppenheimer ultimately reflects on the consequences of scientific discovery."
                ),

                new Movie(UUID.randomUUID().toString(), "Barbie",
                        "Barbie embarks on a journey of self-discovery.",
                        LocalDate.of(2023, 7, 21), 7.5,
                        "Greta Gerwig", List.of(),
                        List.of("Margot Robbie", "Ryan Gosling"),
                        List.of("Comedy", "Fantasy"),
                        "https://image.tmdb.org/t/p/w500/iuFNMS8U5cb6xfzi51Dbkovj7vM.jpg",
                        "Barbie lives a perfect life in Barbieland where everything seems flawless. However, she begins to question her existence and experiences unusual thoughts. This leads her to venture into the real world to find answers. Along the way, she discovers the complexities of human identity and societal expectations. Ken, who follows her, also undergoes his own transformation. Barbie confronts challenges that reshape her understanding of herself. The journey becomes one of growth, independence, and self-acceptance. In the end, she embraces imperfection and chooses her own path."
                ),

                new Movie(UUID.randomUUID().toString(), "The Batman",
                        "Batman uncovers corruption in Gotham.",
                        LocalDate.of(2022, 3, 4), 7.8,
                        "Matt Reeves", List.of(),
                        List.of("Robert Pattinson", "Zoë Kravitz"),
                        List.of("Action", "Crime", "Drama"),
                        "https://image.tmdb.org/t/p/w500/74xTEgt7R36Fpooo50r9T25onhq.jpg",
                        "Batman operates in Gotham as a symbol of fear among criminals. A serial killer known as the Riddler begins targeting corrupt officials. Each clue leads Batman deeper into Gotham’s hidden corruption. He forms an uneasy alliance with Selina Kyle while investigating. The truth reveals connections between powerful figures and his own family. Batman struggles with his identity and purpose as a vigilante. The Riddler’s plan pushes the city into chaos. Batman ultimately evolves from vengeance to a symbol of hope."
                ),

                new Movie(UUID.randomUUID().toString(), "John Wick",
                        "A retired hitman seeks vengeance.",
                        LocalDate.of(2014, 10, 24), 7.4,
                        "Chad Stahelski", List.of(),
                        List.of("Keanu Reeves", "Michael Nyqvist"),
                        List.of("Action", "Crime"),
                        "https://image.tmdb.org/t/p/w500/fZPSd91yGE9fCcCe6OoQr6E3Bev.jpg",
                        "John Wick, a retired assassin, lives a quiet life after losing his wife. His peace is shattered when criminals kill his dog, a final gift from his wife. This act triggers his return to the underworld he left behind. Wick unleashes his deadly skills in a relentless quest for revenge. The criminal underworld fears and respects his reputation. As he fights through enemies, his past resurfaces. The story highlights loyalty, grief, and vengeance. Wick reclaims his identity as one of the most feared assassins."
                ),

                new Movie(UUID.randomUUID().toString(), "Mad Max: Fury Road",
                        "A high-speed chase in a post-apocalyptic wasteland.",
                        LocalDate.of(2015, 5, 15), 8.1,
                        "George Miller", List.of(),
                        List.of("Tom Hardy", "Charlize Theron"),
                        List.of("Action", "Adventure"),
                        "https://image.tmdb.org/t/p/w500/8tZYtuWezp8JbcsvHYO0O46tFbo.jpg",
                        "Max Rockatansky wanders a desolate wasteland where survival is everything. He becomes entangled with Furiosa, who rebels against a tyrannical warlord. Together, they attempt to escape with a group of captives seeking freedom. A relentless chase unfolds across the desert as enemies pursue them. The journey tests their endurance, trust, and will to survive. Furiosa’s mission becomes a symbol of hope and redemption. Max, initially reluctant, finds purpose in helping others. Their fight represents resistance against oppression in a broken world."
                ),

                new Movie(UUID.randomUUID().toString(), "Whiplash",
                        "A drummer faces a ruthless music instructor.",
                        LocalDate.of(2014, 10, 10), 8.5,
                        "Damien Chazelle", List.of(),
                        List.of("Miles Teller", "J.K. Simmons"),
                        List.of("Drama", "Music"),
                        "https://image.tmdb.org/t/p/w500/lIv1QinFqz4dlp5U4lQ6HaiskOZ.jpg",
                        "Andrew is a talented drummer striving to become one of the best. He joins a prestigious music school where he meets an intense instructor, Fletcher. Fletcher pushes Andrew to his limits through harsh and abusive methods. Andrew becomes obsessed with perfection, sacrificing relationships and health. The pressure leads to both growth and breakdown. A defining performance tests everything he has learned. The story explores ambition, discipline, and the cost of greatness. Andrew ultimately proves his determination in a powerful finale."
                ),

                new Movie(UUID.randomUUID().toString(), "La La Land",
                        "A musician and actress fall in love.",
                        LocalDate.of(2016, 12, 9), 8.0,
                        "Damien Chazelle", List.of(),
                        List.of("Ryan Gosling", "Emma Stone"),
                        List.of("Romance", "Drama", "Music"),
                        "https://image.tmdb.org/t/p/w500/uDO8zWDhfWwoFdKS4fzkUJt0Rf0.jpg",
                        "Sebastian and Mia pursue their dreams in Los Angeles while falling in love. Both struggle with the challenges of their careers in music and acting. Their relationship grows as they support each other’s ambitions. However, success begins to pull them in different directions. They must choose between love and their individual dreams. The story blends fantasy and reality through musical sequences. Their journey reflects the sacrifices required for success. In the end, they accept the paths they have chosen."
                ),

                new Movie(UUID.randomUUID().toString(), "Fight Club",
                        "An insomniac forms an underground fight club.",
                        LocalDate.of(1999, 10, 15), 8.8,
                        "David Fincher", List.of(),
                        List.of("Brad Pitt", "Edward Norton"),
                        List.of("Drama"),
                        "https://image.tmdb.org/t/p/w500/bptfVGEQuv6vDTIMVCHjJ9Dz8PX.jpg",
                        "An unnamed narrator struggles with insomnia and a meaningless corporate life. He meets Tyler Durden, a charismatic and rebellious figure. Together, they form an underground fight club as a form of release. The club grows into a larger anti-establishment movement. As the narrator becomes more involved, reality begins to distort. The relationship between him and Tyler reveals a shocking truth. Chaos spreads as their actions escalate. The story explores identity, consumerism, and self-destruction."
                ),

                new Movie(UUID.randomUUID().toString(), "The Social Network",
                        "The founding of Facebook.",
                        LocalDate.of(2010, 10, 1), 7.7,
                        "David Fincher", List.of(),
                        List.of("Jesse Eisenberg", "Andrew Garfield"),
                        List.of("Drama", "Biography"),
                        "https://image.tmdb.org/t/p/w500/n0ybibhJtQ5icDqTp8eRytcIHJx.jpg",
                        "Mark Zuckerberg creates Facebook while studying at Harvard. The platform grows rapidly, changing how people connect online. However, success brings legal battles and personal conflicts. Former friends and partners accuse him of betrayal. The story unfolds through lawsuits that reveal different perspectives. Zuckerberg’s ambition drives him forward despite the consequences. His relationships suffer as the company expands. The film highlights innovation, power, and isolation."
                ),

                new Movie(UUID.randomUUID().toString(), "The Wolf of Wall Street",
                        "A stockbroker rises and falls.",
                        LocalDate.of(2013, 12, 25), 8.2,
                        "Martin Scorsese", List.of(),
                        List.of("Leonardo DiCaprio", "Jonah Hill"),
                        List.of("Crime", "Drama"),
                        "https://image.tmdb.org/t/p/w500/34m2tygAYBGqA9MXKhRDtzYd4MR.jpg",
                        "Jordan Belfort rises from a modest beginning to become a wealthy stockbroker. He builds a firm based on aggressive and often illegal sales tactics. His lifestyle becomes filled with excess, including drugs and lavish parties. As his wealth grows, so does his recklessness. Law enforcement begins to investigate his activities. His empire starts to crumble under pressure. The story portrays the highs and lows of greed and corruption. Belfort ultimately faces the consequences of his actions."
                )

        );

    }
}
