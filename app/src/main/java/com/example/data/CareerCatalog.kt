package com.example.data

import com.example.model.Career
import com.example.model.CareerDomain
import com.example.model.QuizOption
import com.example.model.QuizQuestion
import com.example.model.RoadmapStep
import com.example.model.SalaryTier
import com.example.model.SkillAxis

object CareerCatalog {

    val careers: List<Career> = listOf(
        Career(
            id = "ai_ethics_researcher",
            title = "AI Ethics & Safety Researcher",
            tagline = "Ensure intelligent systems remain fair, transparent, and aligned with human values.",
            domain = CareerDomain.TECH_AI,
            demandOutlook = "Explosive Growth",
            growthPercent = 38,
            medianSalaryUsdK = 148,
            entrySalaryUsdK = 98,
            seniorSalaryUsdK = 215,
            educationPath = "CS, Cognitive Science, or Philosophy + AI Policy",
            workStyle = "Hybrid · Research & Policy Labs",
            impactSummary = "Prevents algorithmic bias in healthcare, hiring, and education while shaping global AI governance.",
            dayInLife = "Audit model outputs for fairness across demographics, design red-teaming evaluations, publish interpretability benchmarks, and collaborate with engineers and policymakers.",
            coreSkills = listOf("Model Auditing", "Python", "Fairness Metrics", "AI Policy", "Interpretability"),
            softSkills = listOf("Ethical Reasoning", "Cross-Functional Diplomacy", "Technical Writing"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Foundations of ML & Ethics", "Learn how neural networks train and study algorithmic bias case studies.", "4 weeks", "Stanford CS224R / Fairness in ML"),
                RoadmapStep(2, "Python & Evaluation Toolkits", "Practice measuring bias and drift with open-source eval frameworks.", "6 weeks", "Python + Scikit-Learn / Hugging Face Evaluate"),
                RoadmapStep(3, "Red-Teaming Portfolio Project", "Publish a structured safety audit report on an open-weight language model.", "4 weeks", "GitHub + Interactive Eval Notebook"),
                RoadmapStep(4, "Policy & Governance Frameworks", "Master NIST AI RMF, EU AI Act principles, and model card standards.", "3 weeks", "NIST AI Risk Management Playbook"),
                RoadmapStep(5, "Research Community & Internships", "Contribute to open AI safety benchmarks and apply to Responsible AI teams.", "Ongoing", "AI Safety & Responsible AI Communities")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 98),
                SalaryTier("Mid", 148),
                SalaryTier("Senior", 185),
                SalaryTier("Lead", 215)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.90f,
                SkillAxis.CREATIVE to 0.55f,
                SkillAxis.SOCIAL_IMPACT to 0.98f,
                SkillAxis.TECHNICAL to 0.78f,
                SkillAxis.LEADERSHIP to 0.82f
            ),
            isFeatured = true
        ),
        Career(
            id = "ml_systems_engineer",
            title = "Machine Learning Engineer",
            tagline = "Architect and deploy neural models that power real-world intelligent products.",
            domain = CareerDomain.TECH_AI,
            demandOutlook = "Very High Demand",
            growthPercent = 36,
            medianSalaryUsdK = 165,
            entrySalaryUsdK = 115,
            seniorSalaryUsdK = 245,
            educationPath = "B.S./M.S. Computer Science, Math, or Self-Taught Portfolio",
            workStyle = "Remote / Hybrid · Product Engineering",
            impactSummary = "Turns cutting-edge research into reliable tools for medical diagnostics, climate modeling, and personalized learning.",
            dayInLife = "Curate high-signal training datasets, fine-tune transformer or vision models, optimize inference latency on edge/cloud GPUs, and monitor production accuracy.",
            coreSkills = listOf("PyTorch", "Python", "Model Optimization", "Vector Search", "MLOps"),
            softSkills = listOf("Systems Thinking", "Experimentation Discipline", "Mentorship"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Linear Algebra & Python Mastery", "Build fluency in NumPy, calculus intuition, and clean software engineering.", "6 weeks", "3Blue1Brown + Python Docs"),
                RoadmapStep(2, "Deep Learning Foundations", "Train CNNs and Transformers from scratch using PyTorch.", "8 weeks", "Fast.ai / DeepLearning.AI"),
                RoadmapStep(3, "End-to-End Deployed Model", "Ship a real inference API or on-device mobile ML feature.", "5 weeks", "ONNX / TFLite / FastAPI"),
                RoadmapStep(4, "MLOps & Evaluation Pipelines", "Implement automated dataset versioning, latency benchmarks, and drift alerts.", "4 weeks", "Weights & Biases / Docker"),
                RoadmapStep(5, "Open-Source & Technical Interviews", "Contribute PRs to ML libraries and practice ML system design.", "Ongoing", "Kaggle & GitHub Portfolio")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 115),
                SalaryTier("Mid", 165),
                SalaryTier("Senior", 205),
                SalaryTier("Lead", 245)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.95f,
                SkillAxis.CREATIVE to 0.60f,
                SkillAxis.SOCIAL_IMPACT to 0.62f,
                SkillAxis.TECHNICAL to 0.98f,
                SkillAxis.LEADERSHIP to 0.68f
            ),
            isFeatured = true
        ),
        Career(
            id = "cybersecurity_architect",
            title = "Cybersecurity Analyst & Architect",
            tagline = "Defend critical digital infrastructure, hospital networks, and user privacy from threats.",
            domain = CareerDomain.TECH_AI,
            demandOutlook = "Critical Shortage",
            growthPercent = 33,
            medianSalaryUsdK = 132,
            entrySalaryUsdK = 85,
            seniorSalaryUsdK = 195,
            educationPath = "Cybersecurity, CS, or Security+ / OSCP Certifications",
            workStyle = "Hybrid · Security Operations",
            impactSummary = "Protects hospitals, clean-energy grids, and citizens' personal data from ransomware and breaches.",
            dayInLife = "Analyze network telemetry anomalies, run penetration tests on new mobile apps, automate incident response playbooks, and harden cloud zero-trust policies.",
            coreSkills = listOf("Network Security", "Threat Modeling", "Linux", "Cloud IAM", "Incident Response"),
            softSkills = listOf("Calm Under Pressure", "Adversarial Mindset", "Clear Reporting"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Networking & Linux Internals", "Understand TCP/IP, DNS, TLS handshakes, and shell scripting.", "5 weeks", "TryHackMe Pre-Security"),
                RoadmapStep(2, "Security Fundamentals & OWASP", "Master common web/mobile vulnerabilities and secure coding patterns.", "6 weeks", "OWASP Top 10 & PortSwigger Labs"),
                RoadmapStep(3, "Home Lab & Capture The Flag", "Build a virtual SOC lab and solve ethical hacking CTF challenges.", "6 weeks", "Hack The Box / Wireshark"),
                RoadmapStep(4, "Industry Certification", "Earn CompTIA Security+ or cloud security specialty credentials.", "4 weeks", "CompTIA Security+ Prep"),
                RoadmapStep(5, "Responsible Disclosure & SOC Role", "Document security write-ups and apply for analyst roles.", "Ongoing", "Public Security Blog")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 85),
                SalaryTier("Mid", 132),
                SalaryTier("Senior", 165),
                SalaryTier("Lead", 195)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.94f,
                SkillAxis.CREATIVE to 0.50f,
                SkillAxis.SOCIAL_IMPACT to 0.80f,
                SkillAxis.TECHNICAL to 0.92f,
                SkillAxis.LEADERSHIP to 0.72f
            )
        ),
        Career(
            id = "spatial_ux_designer",
            title = "Spatial & XR Product Designer",
            tagline = "Craft intuitive 3D interfaces for smart glasses, AR classrooms, and mixed-reality studios.",
            domain = CareerDomain.DESIGN_MEDIA,
            demandOutlook = "Emerging Boom",
            growthPercent = 31,
            medianSalaryUsdK = 138,
            entrySalaryUsdK = 88,
            seniorSalaryUsdK = 192,
            educationPath = "Interaction Design, HCI, Architecture, or 3D Portfolio",
            workStyle = "Studio / Hybrid · Creative Tech",
            impactSummary = "Makes complex surgery training, museum storytelling, and remote collaboration tactile and accessible in 3D space.",
            dayInLife = "Sketch spatial storyboards, prototype hand-eye gesture interactions in Unity or Android XR, run user comfort tests, and refine typography for optical displays.",
            coreSkills = listOf("Spatial UI", "Figma", "3D Prototyping", "HCI Research", "Motion Design"),
            softSkills = listOf("Human Empathy", "Spatial Storytelling", "Visual Critique"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Core UI/UX & Accessibility", "Master typography hierarchy, color contrast, and user journey mapping.", "5 weeks", "Material Design 3 Guidelines"),
                RoadmapStep(2, "3D Geometry & Spatial Ergonomics", "Learn depth cues, field-of-view comfort zones, and voice/gaze input.", "4 weeks", "Android XR Design Docs"),
                RoadmapStep(3, "Interactive Prototype in 3D", "Build a functional AR educational experience in Unity or Figma 3D.", "6 weeks", "Spline / Unity XR Toolkit"),
                RoadmapStep(4, "Usability Testing & Iteration", "Run 5-user think-aloud sessions and measure task completion ease.", "3 weeks", "Maze / User Research Playbook"),
                RoadmapStep(5, "Interactive Case Study Portfolio", "Publish 3 deep spatial UX case studies with video walkthroughs.", "Ongoing", "Behance / Personal Portfolio")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 88),
                SalaryTier("Mid", 138),
                SalaryTier("Senior", 170),
                SalaryTier("Lead", 192)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.65f,
                SkillAxis.CREATIVE to 0.98f,
                SkillAxis.SOCIAL_IMPACT to 0.76f,
                SkillAxis.TECHNICAL to 0.72f,
                SkillAxis.LEADERSHIP to 0.70f
            ),
            isFeatured = true
        ),
        Career(
            id = "product_ux_designer",
            title = "Product Experience (UX) Designer",
            tagline = "Transform complex technology into joyful, inclusive, human-centered mobile apps.",
            domain = CareerDomain.DESIGN_MEDIA,
            demandOutlook = "Strong Growth",
            growthPercent = 24,
            medianSalaryUsdK = 124,
            entrySalaryUsdK = 80,
            seniorSalaryUsdK = 178,
            educationPath = "Design, Psychology, HCI, or Case-Study Bootcamp",
            workStyle = "Remote / Hybrid · Cross-Functional Pods",
            impactSummary = "Champions accessibility for neurodiverse users, seniors, and underserved communities across everyday digital tools.",
            dayInLife = "Interview users to uncover pain points, wire-frame rapid flows in Figma, partner with Android engineers on motion tokens, and validate designs via A/B tests.",
            coreSkills = listOf("User Research", "Figma Systems", "Interaction Design", "Accessibility", "Prototyping"),
            softSkills = listOf("Active Listening", "Storytelling", "Facilitating Workshops"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Design Thinking & Empathy", "Practice user interviews, problem framing, and persona synthesis.", "4 weeks", "Google UX Design Foundations"),
                RoadmapStep(2, "Visual Systems & Typography", "Build a reusable Material 3 design system in Figma with tokens.", "5 weeks", "Figma Auto-Layout & M3 Kit"),
                RoadmapStep(3, "Redesign an Accessibility Flow", "Audit a real community app for TalkBack and contrast, then redesign it.", "4 weeks", "WCAG 2.2 Checklist"),
                RoadmapStep(4, "Interactive Motion Prototypes", "Create micro-interactions and test prototypes with real users.", "4 weeks", "ProtoPie / Figma Variables"),
                RoadmapStep(5, "Portfolio Storytelling", "Present problem, process, trade-offs, and measurable outcomes.", "Ongoing", "3 End-to-End Case Studies")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 80),
                SalaryTier("Mid", 124),
                SalaryTier("Senior", 155),
                SalaryTier("Lead", 178)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.72f,
                SkillAxis.CREATIVE to 0.94f,
                SkillAxis.SOCIAL_IMPACT to 0.86f,
                SkillAxis.TECHNICAL to 0.58f,
                SkillAxis.LEADERSHIP to 0.78f
            )
        ),
        Career(
            id = "creative_technologist",
            title = "Creative Technologist & Motion Lead",
            tagline = "Blend generative code, real-time shaders, and storytelling into unforgettable experiences.",
            domain = CareerDomain.DESIGN_MEDIA,
            demandOutlook = "High Demand",
            growthPercent = 27,
            medianSalaryUsdK = 128,
            entrySalaryUsdK = 82,
            seniorSalaryUsdK = 180,
            educationPath = "Media Arts, Computer Graphics, or Creative Coding",
            workStyle = "Studio · Interactive Media",
            impactSummary = "Creates interactive science exhibits, accessible data journalism, and expressive digital art tools.",
            dayInLife = "Write custom Jetpack Compose Canvas or GLSL shaders, build interactive museum prototypes, tune spring physics, and bridge art directors with core engineers.",
            coreSkills = listOf("Compose Canvas", "GLSL Shaders", "Motion Physics", "Generative Art", "Sound Sync"),
            softSkills = listOf("Playful Curiosity", "Rapid Prototyping", "Artistic Direction"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Creative Coding Basics", "Explore procedural geometry, trigonometry, and particle systems.", "4 weeks", "The Coding Train / p5.js"),
                RoadmapStep(2, "Shaders & Real-Time Graphics", "Learn fragment shaders and hardware-accelerated animation.", "6 weeks", "The Book of Shaders"),
                RoadmapStep(3, "Mobile Interactive Piece", "Build an interactive audio-reactive or sensor-driven mobile canvas.", "5 weeks", "Jetpack Compose Canvas + AGSL"),
                RoadmapStep(4, "Physical Computing / Sensors", "Connect camera, tilt, or microcontroller inputs to live visuals.", "4 weeks", "Arduino / Android Sensors"),
                RoadmapStep(5, "Showcase & Studio Collaborations", "Share daily creative experiments and build a reel.", "Ongoing", "Demo Reel & Open Source")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 82),
                SalaryTier("Mid", 128),
                SalaryTier("Senior", 158),
                SalaryTier("Lead", 180)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.68f,
                SkillAxis.CREATIVE to 0.99f,
                SkillAxis.SOCIAL_IMPACT to 0.66f,
                SkillAxis.TECHNICAL to 0.84f,
                SkillAxis.LEADERSHIP to 0.65f
            )
        ),
        Career(
            id = "genomic_data_scientist",
            title = "Genomic & Bioinformatics Scientist",
            tagline = "Decode DNA sequences with algorithms to unlock personalized precision medicine.",
            domain = CareerDomain.HEALTH_BIO,
            demandOutlook = "Rapid Growth",
            growthPercent = 29,
            medianSalaryUsdK = 136,
            entrySalaryUsdK = 90,
            seniorSalaryUsdK = 188,
            educationPath = "Bioinformatics, Computational Biology, or Genomics",
            workStyle = "Hybrid · Biotech & Research Hospitals",
            impactSummary = "Accelerates rare-disease diagnosis, targeted cancer therapies, and pandemic variant tracking.",
            dayInLife = "Run sequence alignment pipelines on cloud clusters, identify genetic biomarkers with statistical models, and visualize mutation pathways for clinical teams.",
            coreSkills = listOf("Bioinformatics", "Python / R", "Statistical Genomics", "Nextflow", "Data Viz"),
            softSkills = listOf("Scientific Rigor", "Interdisciplinary Fluency", "Attention to Detail"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Molecular Biology & Python", "Understand DNA/RNA transcription and data manipulation in Pandas.", "5 weeks", "Rosalind Bioinformatics Problems"),
                RoadmapStep(2, "Sequence Analysis Pipelines", "Practice FASTQ quality control, alignment, and variant calling.", "6 weeks", "Bioconductor / Galaxy Project"),
                RoadmapStep(3, "Biostatistics & ML Clustering", "Apply PCA, survival analysis, and differential gene expression.", "5 weeks", "R / Scanpy Single-Cell Tutorials"),
                RoadmapStep(4, "Reproducible Cloud Workflows", "Containerize a public genomic analysis using Nextflow and Docker.", "4 weeks", "nf-core Open Pipelines"),
                RoadmapStep(5, "Preprint or Open Dataset Study", "Analyze public TCGA or 1000 Genomes datasets for your portfolio.", "Ongoing", "NCBI GEO / Kaggle Bio")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 90),
                SalaryTier("Mid", 136),
                SalaryTier("Senior", 166),
                SalaryTier("Lead", 188)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.96f,
                SkillAxis.CREATIVE to 0.52f,
                SkillAxis.SOCIAL_IMPACT to 0.92f,
                SkillAxis.TECHNICAL to 0.86f,
                SkillAxis.LEADERSHIP to 0.64f
            ),
            isFeatured = true
        ),
        Career(
            id = "biomedical_robotics_engineer",
            title = "Biomedical Robotics Engineer",
            tagline = "Design smart prosthetics, surgical assist bots, and rehabilitation exoskeletons.",
            domain = CareerDomain.HEALTH_BIO,
            demandOutlook = "High Demand",
            growthPercent = 26,
            medianSalaryUsdK = 126,
            entrySalaryUsdK = 84,
            seniorSalaryUsdK = 174,
            educationPath = "Biomedical, Mechanical, or Mechatronics Engineering",
            workStyle = "On-Site Lab · Hardware + Firmware",
            impactSummary = "Restores mobility and independence for patients recovering from stroke, injury, or limb loss.",
            dayInLife = "CAD-model lightweight carbon actuators, process EMG muscle signals in embedded C++, test safety torque limits with clinicians, and iterate ergonomics.",
            coreSkills = listOf("Embedded C++", "CAD Design", "Control Systems", "EMG Sensors", "FDA Safety"),
            softSkills = listOf("Patient Empathy", "Hands-On Grit", "Precision Testing"),
            roadmapSteps = listOf(
                RoadmapStep(1, "CAD & Mechanics Fundamentals", "Design 3D-printable mechanical linkages and learn biomechanics.", "5 weeks", "Onshape / Fusion 360"),
                RoadmapStep(2, "Microcontrollers & Sensors", "Read force, IMU, and muscle-signal sensors using STM32 or ESP32.", "6 weeks", "Embedded C++ & PID Control"),
                RoadmapStep(3, "Build a Mini Assistive Prototype", "Create a servo-driven gripper controlled by gesture or EMG input.", "6 weeks", "Open Bionics / Hackaday Projects"),
                RoadmapStep(4, "Medical Device Quality & Testing", "Learn ISO 13485 risk analysis and human-factors validation.", "3 weeks", "FDA Human Factors Guidance"),
                RoadmapStep(5, "Lab Research & MedTech Teams", "Partner with university rehab labs or assistive-tech startups.", "Ongoing", "IEEE EMBS Community")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 84),
                SalaryTier("Mid", 126),
                SalaryTier("Senior", 154),
                SalaryTier("Lead", 174)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.86f,
                SkillAxis.CREATIVE to 0.76f,
                SkillAxis.SOCIAL_IMPACT to 0.95f,
                SkillAxis.TECHNICAL to 0.90f,
                SkillAxis.LEADERSHIP to 0.66f
            )
        ),
        Career(
            id = "digital_health_strategist",
            title = "Digital Health Product Strategist",
            tagline = "Scale telehealth platforms, mental wellness tools, and AI-assisted care workflows.",
            domain = CareerDomain.HEALTH_BIO,
            demandOutlook = "Strong Growth",
            growthPercent = 28,
            medianSalaryUsdK = 129,
            entrySalaryUsdK = 82,
            seniorSalaryUsdK = 182,
            educationPath = "Public Health, Health Informatics, or Product Management",
            workStyle = "Remote / Hybrid · HealthTech",
            impactSummary = "Brings preventive healthcare and mental health support to rural and underserved populations via mobile.",
            dayInLife = "Shadow clinicians to spot burnout bottlenecks, prioritize HIPAA-safe mobile features, measure patient adherence outcomes, and coordinate clinical trials.",
            coreSkills = listOf("Health Informatics", "HIPAA Privacy", "Product Strategy", "Clinical Outcomes", "UX Flows"),
            softSkills = listOf("Compassion", "Stakeholder Alignment", "Systems Empathy"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Healthcare Systems & Equity", "Study telehealth adoption barriers and patient-centered care models.", "4 weeks", "WHO Digital Health Guidelines"),
                RoadmapStep(2, "Health Data Standards (FHIR)", "Learn how EHRs and mobile health apps exchange clinical data safely.", "5 weeks", "HL7 FHIR Intro Labs"),
                RoadmapStep(3, "Patient App Case Study", "Design a medication adherence or rural triage mobile product spec.", "4 weeks", "Product Spec + Wireframes"),
                RoadmapStep(4, "Privacy & Clinical Evidence", "Understand HIPAA/GDPR safeguards and clinical outcome metrics.", "4 weeks", "Digital Therapeutics Alliance"),
                RoadmapStep(5, "HealthTech Fellowships", "Join digital health accelerators or hospital innovation hubs.", "Ongoing", "Rock Health / HLTH Community")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 82),
                SalaryTier("Mid", 129),
                SalaryTier("Senior", 158),
                SalaryTier("Lead", 182)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.78f,
                SkillAxis.CREATIVE to 0.70f,
                SkillAxis.SOCIAL_IMPACT to 0.96f,
                SkillAxis.TECHNICAL to 0.60f,
                SkillAxis.LEADERSHIP to 0.88f
            )
        ),
        Career(
            id = "climate_systems_engineer",
            title = "Climate Tech & Grid Engineer",
            tagline = "Optimize solar microgrids, battery storage, and clean energy software at planetary scale.",
            domain = CareerDomain.CLIMATE_SCI,
            demandOutlook = "Explosive Growth",
            growthPercent = 41,
            medianSalaryUsdK = 135,
            entrySalaryUsdK = 88,
            seniorSalaryUsdK = 190,
            educationPath = "Electrical, Energy Systems, Environmental, or CS",
            workStyle = "Hybrid · Clean Energy Labs",
            impactSummary = "Directly cuts carbon emissions by making renewable power grids resilient, affordable, and smart.",
            dayInLife = "Forecast solar/wind generation with weather telemetry, simulate battery dispatch algorithms, monitor smart-inverter IoT fleets, and lower peak grid waste.",
            coreSkills = listOf("Energy Modeling", "Python", "Grid Optimization", "IoT Telemetry", "Carbon Accounting"),
            softSkills = listOf("Mission Drive", "Long-Horizon Thinking", "Cross-Discipline Teamwork"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Energy & Climate Fundamentals", "Understand kilowatt-hours, grid load balancing, and decarbonization wedges.", "4 weeks", "MIT Energy Initiative / Drawdown"),
                RoadmapStep(2, "Time-Series Data Analysis", "Forecast renewable energy output using Python and weather datasets.", "5 weeks", "Open Power System Data"),
                RoadmapStep(3, "Microgrid Simulation Project", "Model a solar + battery dispatch optimizer for a community school.", "5 weeks", "PyPSA / EnergyPlus"),
                RoadmapStep(4, "Clean Tech Policy & Markets", "Learn carbon credits, utility tariffs, and clean-energy economics.", "3 weeks", "Work on Climate Guides"),
                RoadmapStep(5, "Climate Fellowships & Labs", "Join open climate data projects or clean-energy startups.", "Ongoing", "ClimateAction.tech")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 88),
                SalaryTier("Mid", 135),
                SalaryTier("Senior", 168),
                SalaryTier("Lead", 190)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.91f,
                SkillAxis.CREATIVE to 0.62f,
                SkillAxis.SOCIAL_IMPACT to 0.99f,
                SkillAxis.TECHNICAL to 0.88f,
                SkillAxis.LEADERSHIP to 0.74f
            ),
            isFeatured = true
        ),
        Career(
            id = "urban_sustainability_planner",
            title = "Smart & Sustainable Urban Planner",
            tagline = "Reimagine cities with walkable green corridors, heat-resilient parks, and clean transit.",
            domain = CareerDomain.CLIMATE_SCI,
            demandOutlook = "Steady Growth",
            growthPercent = 21,
            medianSalaryUsdK = 104,
            entrySalaryUsdK = 68,
            seniorSalaryUsdK = 148,
            educationPath = "Urban Planning, GIS, Architecture, or Environmental Policy",
            workStyle = "Hybrid · Civic & Urban Studios",
            impactSummary = "Cools urban heat islands, reduces commute times, and builds thriving, flood-resilient neighborhoods.",
            dayInLife = "Map transit equity gaps using GIS layers, host community design workshops with residents, model urban tree-canopy cooling, and draft zoning proposals.",
            coreSkills = listOf("GIS Mapping", "Urban Design", "Transit Analytics", "Climate Resilience", "Policy"),
            softSkills = listOf("Community Facilitation", "Public Speaking", "Visual Storytelling"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Civic Design & Zoning Basics", "Study 15-minute cities, complete streets, and transit-oriented design.", "4 weeks", "NACTO Urban Street Guides"),
                RoadmapStep(2, "QGIS & Spatial Data Mapping", "Analyze census, heat-island, and transit access maps in QGIS.", "5 weeks", "QGIS Open Training"),
                RoadmapStep(3, "Neighborhood Redesign Proposal", "Create a visual before/after green corridor plan for your local area.", "5 weeks", "QGIS + SketchUp / Illustrator"),
                RoadmapStep(4, "Community Engagement Practice", "Run participatory surveys and synthesize resident feedback.", "3 weeks", "Civic Tech Playbooks"),
                RoadmapStep(5, "Municipal & Studio Fellowships", "Apply to city planning offices or sustainable architecture firms.", "Ongoing", "APA / Civic Innovation Labs")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 68),
                SalaryTier("Mid", 104),
                SalaryTier("Senior", 128),
                SalaryTier("Lead", 148)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.74f,
                SkillAxis.CREATIVE to 0.82f,
                SkillAxis.SOCIAL_IMPACT to 0.97f,
                SkillAxis.TECHNICAL to 0.56f,
                SkillAxis.LEADERSHIP to 0.85f
            )
        ),
        Career(
            id = "quantum_computing_researcher",
            title = "Quantum Algorithm Researcher",
            tagline = "Harness quantum mechanics to solve chemistry, materials, and logistics breakthroughs.",
            domain = CareerDomain.CLIMATE_SCI,
            demandOutlook = "Frontier Field",
            growthPercent = 34,
            medianSalaryUsdK = 158,
            entrySalaryUsdK = 108,
            seniorSalaryUsdK = 230,
            educationPath = "Physics, Quantum Info, Applied Math, or CS",
            workStyle = "Research Lab / Hybrid",
            impactSummary = "Could revolutionize battery chemistry, nitrogen fixation for agriculture, and drug discovery.",
            dayInLife = "Design error-mitigated quantum circuits in Qiskit or Cirq, simulate molecular ground states, benchmark qubit noise, and co-author research papers.",
            coreSkills = listOf("Quantum Circuits", "Linear Algebra", "Qiskit / Cirq", "Error Mitigation", "Python"),
            softSkills = listOf("Deep Focus", "Abstract Reasoning", "Academic Collaboration"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Complex Linear Algebra", "Master vector spaces, eigenvalues, and tensor products.", "5 weeks", "MIT 18.06 + Quantum Country"),
                RoadmapStep(2, "Qubits, Gates & Entanglement", "Simulate Bell states, Grover's, and Shor's algorithms in Python.", "6 weeks", "IBM Quantum Learning / Qiskit"),
                RoadmapStep(3, "Variational Quantum Algorithms", "Run VQE simulations for simple molecular energy problems.", "6 weeks", "PennyLane / Cirq Tutorials"),
                RoadmapStep(4, "Noise & Error Correction", "Explore surface codes and hardware noise modeling.", "5 weeks", "arXiv Survey Papers"),
                RoadmapStep(5, "Quantum Hackathons & Research", "Participate in global quantum hackathons and research internships.", "Ongoing", "Unitary Fund / Qiskit Events")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 108),
                SalaryTier("Mid", 158),
                SalaryTier("Senior", 198),
                SalaryTier("Lead", 230)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.99f,
                SkillAxis.CREATIVE to 0.68f,
                SkillAxis.SOCIAL_IMPACT to 0.72f,
                SkillAxis.TECHNICAL to 0.96f,
                SkillAxis.LEADERSHIP to 0.60f
            )
        ),
        Career(
            id = "social_impact_entrepreneur",
            title = "Social Impact Founder & Strategist",
            tagline = "Build sustainable ventures that tackle education gaps, financial inclusion, and community wealth.",
            domain = CareerDomain.BUSINESS_IMPACT,
            demandOutlook = "High Appeal",
            growthPercent = 25,
            medianSalaryUsdK = 118,
            entrySalaryUsdK = 72,
            seniorSalaryUsdK = 185,
            educationPath = "Social Innovation, Business, Design, or Lived Experience",
            workStyle = "Dynamic · Field + Venture Studio",
            impactSummary = "Creates self-sustaining businesses whose core metric of success is measurable human uplift.",
            dayInLife = "Interview community partners, test low-cost MVP solutions in the field, pitch impact investors, track social ROI metrics, and mentor a mission-driven team.",
            coreSkills = listOf("Impact Modeling", "MVP Validation", "Unit Economics", "Grant & VC Pitching", "Operations"),
            softSkills = listOf("Resilient Leadership", "Persuasive Storytelling", "Resourcefulness"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Problem Discovery in the Field", "Talk to 25 real people affected by a problem before building anything.", "3 weeks", "The Mom Test / IDEO Field Guide"),
                RoadmapStep(2, "Theory of Change & Economics", "Map how your venture creates social value AND stays financially viable.", "4 weeks", "Acumen Academy Courses"),
                RoadmapStep(3, "No-Code or Lean Pilot", "Launch a small 30-day pilot with real users and measure outcomes.", "5 weeks", "Lean Impact Methodology"),
                RoadmapStep(4, "Pitch Deck & Storytelling", "Craft a crisp 5-minute narrative combining human story and traction.", "3 weeks", "Y Combinator / Echoing Green Guides"),
                RoadmapStep(5, "Incubators & Impact Funds", "Apply to youth innovation challenges and social venture accelerators.", "Ongoing", "Ashoka / Global Innovation Challenges")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 72),
                SalaryTier("Mid", 118),
                SalaryTier("Senior", 152),
                SalaryTier("Lead", 185)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.72f,
                SkillAxis.CREATIVE to 0.85f,
                SkillAxis.SOCIAL_IMPACT to 0.98f,
                SkillAxis.TECHNICAL to 0.45f,
                SkillAxis.LEADERSHIP to 0.98f
            ),
            isFeatured = true
        ),
        Career(
            id = "fintech_product_manager",
            title = "FinTech Product Manager",
            tagline = "Design inclusive banking, micro-investing, and fraud-safe payment apps for millions.",
            domain = CareerDomain.BUSINESS_IMPACT,
            demandOutlook = "High Demand",
            growthPercent = 27,
            medianSalaryUsdK = 152,
            entrySalaryUsdK = 102,
            seniorSalaryUsdK = 220,
            educationPath = "Business, Economics, CS, or Data Analytics",
            workStyle = "Hybrid · Product Leadership",
            impactSummary = "Empowers first-time savers, small merchants, and gig workers with transparent financial tools.",
            dayInLife = "Analyze funnel conversion metrics in SQL, align engineering, design, and compliance teams, prioritize roadmap bets, and launch features with safety guardrails.",
            coreSkills = listOf("Product Strategy", "SQL & Analytics", "Payments Rails", "A/B Testing", "Risk Compliance"),
            softSkills = listOf("Decisiveness", "Executive Communication", "User Advocacy"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Product Sense & User Economics", "Deconstruct how top financial apps solve trust and onboarding friction.", "4 weeks", "Reforge / Lenny's Podcast"),
                RoadmapStep(2, "SQL & Funnel Metrics", "Write queries to measure retention, activation, and cohort health.", "4 weeks", "Mode SQL Tutorial"),
                RoadmapStep(3, "FinTech PRD Case Study", "Write a product requirements doc for an inclusive youth savings feature.", "4 weeks", "Sample PRD + Metrics Tree"),
                RoadmapStep(4, "Payments, Fraud & Trust Basics", "Learn KYC, UPI/ACH rails, and behavioral nudges for saving.", "4 weeks", "FinTech Blueprints"),
                RoadmapStep(5, "APM Programs & Product Pods", "Apply to Associate Product Manager rotations or launch a side app.", "Ongoing", "APM List & Product Teardowns")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 102),
                SalaryTier("Mid", 152),
                SalaryTier("Senior", 188),
                SalaryTier("Lead", 220)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.88f,
                SkillAxis.CREATIVE to 0.68f,
                SkillAxis.SOCIAL_IMPACT to 0.72f,
                SkillAxis.TECHNICAL to 0.70f,
                SkillAxis.LEADERSHIP to 0.95f
            )
        ),
        Career(
            id = "edtech_learning_designer",
            title = "EdTech & AI Learning Designer",
            tagline = "Craft interactive curricula, gamified mobile labs, and personalized tutoring experiences.",
            domain = CareerDomain.BUSINESS_IMPACT,
            demandOutlook = "Growing Fast",
            growthPercent = 24,
            medianSalaryUsdK = 108,
            entrySalaryUsdK = 70,
            seniorSalaryUsdK = 152,
            educationPath = "Education Tech, Cognitive Science, or Instructional Design",
            workStyle = "Remote · EdTech Studios",
            impactSummary = "Makes world-class STEM, coding, and career skills joyful and accessible for learners everywhere.",
            dayInLife = "Design bite-sized interactive simulations, test adaptive quiz difficulty curves, collaborate with animators and AI engineers, and track learner mastery gains.",
            coreSkills = listOf("Learning Science", "Gamification", "Curriculum Design", "Assessment Metrics", "Storyboarding"),
            softSkills = listOf("Pedagogical Empathy", "Clarity", "Creative Enthusiasm"),
            roadmapSteps = listOf(
                RoadmapStep(1, "Cognitive Load & Mastery Learning", "Study spaced repetition, scaffolding, and active recall techniques.", "4 weeks", "Make It Stick / Learning How to Learn"),
                RoadmapStep(2, "Interactive Storyboarding", "Design a 10-minute interactive mobile lesson with instant feedback loops.", "4 weeks", "Figma / Twine / Articulate"),
                RoadmapStep(3, "Gamification Without Burnout", "Balance intrinsic curiosity with meaningful progress milestones.", "4 weeks", "Octalysis Framework"),
                RoadmapStep(4, "Pilot With 10 Real Learners", "Measure pre/post comprehension scores and iterate confusing steps.", "4 weeks", "Classroom or Peer Pilot"),
                RoadmapStep(5, "EdTech Portfolio & Studios", "Showcase interactive learning prototypes to EdTech product teams.", "Ongoing", "EdSurge & Learning Design Hubs")
            ),
            salaryTiers = listOf(
                SalaryTier("Entry", 70),
                SalaryTier("Mid", 108),
                SalaryTier("Senior", 134),
                SalaryTier("Lead", 152)
            ),
            axisProfile = mapOf(
                SkillAxis.ANALYTICAL to 0.70f,
                SkillAxis.CREATIVE to 0.88f,
                SkillAxis.SOCIAL_IMPACT to 0.95f,
                SkillAxis.TECHNICAL to 0.62f,
                SkillAxis.LEADERSHIP to 0.80f
            )
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            prompt = "When you join a brand-new innovation team, what role feels most natural?",
            categoryHint = "Team Role & Instinct",
            options = listOf(
                QuizOption(
                    id = "q1_a",
                    text = "Architecting the core system or code",
                    subtext = "Diving deep into logic, data pipelines, and building how it works.",
                    weights = mapOf(SkillAxis.TECHNICAL to 1.0f, SkillAxis.ANALYTICAL to 0.8f)
                ),
                QuizOption(
                    id = "q1_b",
                    text = "Designing the look, feel & user flow",
                    subtext = "Crafting intuitive visuals, motion, and delightful interactions.",
                    weights = mapOf(SkillAxis.CREATIVE to 1.0f, SkillAxis.SOCIAL_IMPACT to 0.4f)
                ),
                QuizOption(
                    id = "q1_c",
                    text = "Rallying the vision & strategy",
                    subtext = "Aligning people, defining the mission, and pitching the impact.",
                    weights = mapOf(SkillAxis.LEADERSHIP to 1.0f, SkillAxis.SOCIAL_IMPACT to 0.6f)
                ),
                QuizOption(
                    id = "q1_d",
                    text = "Championing human & planetary outcomes",
                    subtext = "Making sure the project truly helps communities and solves real needs.",
                    weights = mapOf(SkillAxis.SOCIAL_IMPACT to 1.0f, SkillAxis.ANALYTICAL to 0.4f)
                )
            )
        ),
        QuizQuestion(
            id = "q2",
            prompt = "Which weekend deep-dive project sounds genuinely exciting to you?",
            categoryHint = "Curiosity Spark",
            options = listOf(
                QuizOption(
                    id = "q2_a",
                    text = "Training an AI model or cracking a security puzzle",
                    subtext = "Experimenting with algorithms, benchmarks, and edge cases.",
                    weights = mapOf(SkillAxis.TECHNICAL to 0.9f, SkillAxis.ANALYTICAL to 0.9f)
                ),
                QuizOption(
                    id = "q2_b",
                    text = "Prototyping an AR experience or interactive art app",
                    subtext = "Blending aesthetics, spatial layout, and tactile animations.",
                    weights = mapOf(SkillAxis.CREATIVE to 1.0f, SkillAxis.TECHNICAL to 0.4f)
                ),
                QuizOption(
                    id = "q2_c",
                    text = "Analyzing climate or health datasets for insights",
                    subtext = "Finding hidden patterns in biology, clean energy, or cities.",
                    weights = mapOf(SkillAxis.ANALYTICAL to 0.9f, SkillAxis.SOCIAL_IMPACT to 0.8f)
                ),
                QuizOption(
                    id = "q2_d",
                    text = "Launching a campus/community initiative",
                    subtext = "Organizing peers, testing an idea with users, and scaling it.",
                    weights = mapOf(SkillAxis.LEADERSHIP to 0.9f, SkillAxis.SOCIAL_IMPACT to 0.8f)
                )
            )
        ),
        QuizQuestion(
            id = "q3",
            prompt = "How do you prefer to solve a tough, ambiguous problem?",
            categoryHint = "Problem-Solving Style",
            options = listOf(
                QuizOption(
                    id = "q3_a",
                    text = "Break it down with math, data & evidence",
                    subtext = "Build a structured hypothesis and test every variable.",
                    weights = mapOf(SkillAxis.ANALYTICAL to 1.0f, SkillAxis.TECHNICAL to 0.5f)
                ),
                QuizOption(
                    id = "q3_b",
                    text = "Sketch multiple visual angles & remix ideas",
                    subtext = "Explore unconventional metaphors until something clicks.",
                    weights = mapOf(SkillAxis.CREATIVE to 1.0f, SkillAxis.LEADERSHIP to 0.3f)
                ),
                QuizOption(
                    id = "q3_c",
                    text = "Talk directly with people affected by it",
                    subtext = "Listen for lived experiences and ethical blind spots.",
                    weights = mapOf(SkillAxis.SOCIAL_IMPACT to 1.0f, SkillAxis.CREATIVE to 0.4f)
                ),
                QuizOption(
                    id = "q3_d",
                    text = "Map trade-offs and ship a fast pilot",
                    subtext = "Make a decisive call, gather feedback, and iterate rapidly.",
                    weights = mapOf(SkillAxis.LEADERSHIP to 0.9f, SkillAxis.ANALYTICAL to 0.5f)
                )
            )
        ),
        QuizQuestion(
            id = "q4",
            prompt = "Which headline about your future work would make you proudest?",
            categoryHint = "Long-Term Purpose",
            options = listOf(
                QuizOption(
                    id = "q4_a",
                    text = "\"New clean-energy & biotech breakthrough scales globally\"",
                    subtext = "Science and engineering solving urgent planetary and health crises.",
                    weights = mapOf(SkillAxis.SOCIAL_IMPACT to 0.9f, SkillAxis.TECHNICAL to 0.7f, SkillAxis.ANALYTICAL to 0.7f)
                ),
                QuizOption(
                    id = "q4_b",
                    text = "\"Award-winning accessible interface delights 10M learners\"",
                    subtext = "Creative craft making technology deeply human and joyful.",
                    weights = mapOf(SkillAxis.CREATIVE to 0.9f, SkillAxis.SOCIAL_IMPACT to 0.7f)
                ),
                QuizOption(
                    id = "q4_c",
                    text = "\"Next-gen AI safety & defense architecture sets standard\"",
                    subtext = "Deep technical mastery protecting systems and society.",
                    weights = mapOf(SkillAxis.TECHNICAL to 1.0f, SkillAxis.ANALYTICAL to 0.8f)
                ),
                QuizOption(
                    id = "q4_d",
                    text = "\"Student-founded social venture transforms opportunity\"",
                    subtext = "Entrepreneurial leadership building sustainable change.",
                    weights = mapOf(SkillAxis.LEADERSHIP to 1.0f, SkillAxis.SOCIAL_IMPACT to 0.9f)
                )
            )
        ),
        QuizQuestion(
            id = "q5",
            prompt = "What kind of daily toolkit feels most energizing to master?",
            categoryHint = "Daily Craft",
            options = listOf(
                QuizOption(
                    id = "q5_a",
                    text = "Python, PyTorch, Cloud & Security terminals",
                    subtext = "Building and debugging software systems at high precision.",
                    weights = mapOf(SkillAxis.TECHNICAL to 1.0f, SkillAxis.ANALYTICAL to 0.6f)
                ),
                QuizOption(
                    id = "q5_b",
                    text = "Figma, 3D prototypes, Shaders & Storyboards",
                    subtext = "Shaping pixels, motion curves, and spatial layouts.",
                    weights = mapOf(SkillAxis.CREATIVE to 1.0f)
                ),
                QuizOption(
                    id = "q5_c",
                    text = "Data notebooks, GIS maps, & Scientific labs",
                    subtext = "Testing hypotheses on real-world biological or climate data.",
                    weights = mapOf(SkillAxis.ANALYTICAL to 0.9f, SkillAxis.TECHNICAL to 0.5f, SkillAxis.SOCIAL_IMPACT to 0.6f)
                ),
                QuizOption(
                    id = "q5_d",
                    text = "Roadmaps, User Workshops, & Strategy Decks",
                    subtext = "Guiding cross-functional teams from idea to launch.",
                    weights = mapOf(SkillAxis.LEADERSHIP to 1.0f, SkillAxis.CREATIVE to 0.4f)
                )
            )
        ),
        QuizQuestion(
            id = "q6",
            prompt = "In a fast-changing job market, what keeps you motivated?",
            categoryHint = "Growth Mindset",
            options = listOf(
                QuizOption(
                    id = "q6_a",
                    text = "Staying on the frontier of deep tech & AI",
                    subtext = "Continuously learning hard technical and mathematical skills.",
                    weights = mapOf(SkillAxis.TECHNICAL to 0.9f, SkillAxis.ANALYTICAL to 0.7f)
                ),
                QuizOption(
                    id = "q6_b",
                    text = "Inventing fresh ways people express & learn",
                    subtext = "Experimenting with new media, design, and interactivity.",
                    weights = mapOf(SkillAxis.CREATIVE to 0.9f, SkillAxis.SOCIAL_IMPACT to 0.5f)
                ),
                QuizOption(
                    id = "q6_c",
                    text = "Knowing every hour of work helps real people",
                    subtext = "Measuring success in health, equity, and sustainability.",
                    weights = mapOf(SkillAxis.SOCIAL_IMPACT to 1.0f)
                ),
                QuizOption(
                    id = "q6_d",
                    text = "Growing into a builder who leads teams & ventures",
                    subtext = "Turning bold ideas into real products with lasting reach.",
                    weights = mapOf(SkillAxis.LEADERSHIP to 1.0f, SkillAxis.ANALYTICAL to 0.4f)
                )
            )
        )
    )

    fun getCareerById(id: String): Career? = careers.find { it.id == id }
}
