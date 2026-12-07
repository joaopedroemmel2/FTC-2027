Esse é o código para a temporada 2027-2028 da FTC. 
Em resumo, tudo estará pronto e o objetivo da equipe de programação
será apenas realizar calibrações para os mecanismos. 





Existem alguns tipos de desafio que a FTC oferece:
Shooting (lançamento de elementos de jogo esféricos Ex:Decode, Biobuzz)
Stacking (Empilhar elementos de jogo Ex: Powerplay)
Pick and Place (Coletar elementos de jogo e movê-los Ex: Into the Deep)

Para cada tipo de desafio, é necessário sistemas de mecanismo diferentes.
No Shooting é necessário: Intake, Outtake e Drivetrain
No Stacking é necessário: Claw, e Drivetrain
No Pick and Place é necessário: Claw e Drivetrain


Como não é possível saber o desafio até um pouco antes de setembro, 
haveram programações de todos os tipos de mecanismo possíveis.

Agora, está o passo a passo de como calibrar as coisas que todo robô precisa:
1. Pedropathing 
    1.1 para começar, suba o código para o robô e abra http://192.168.43.1:10158
    1.2 Após isso, comece pelo setup Mecanum
    1.3 E por fim, coloque o arquivo gerado MecanumConfig no Constants.java
    1.4 continue com as outras calibragens, seguindo processo parecidos
    1.5 com o autotuner do pedropathing, é possível pegar automaticamente os offsets da odometria.
2. Limelight
    2.1 Abra http://limelight.local:5801
    2.2 configure as pipelines(0 Apriltag, 1 elemento azul 2 elemento vermelho)
    3.3 configure também a ShooterTable com distância relativa a rpm
3. PID
    3.1 Dependendo do mecanismo, utilize os tuners necessários.
4. Odometria
    4.1 Na classe mecanumDrive, é necessário configurar a odometria e offsets (use o autotune).